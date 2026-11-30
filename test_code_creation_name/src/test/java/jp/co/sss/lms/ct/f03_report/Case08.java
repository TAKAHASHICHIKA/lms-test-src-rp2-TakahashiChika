package jp.co.sss.lms.ct.f03_report;

import static jp.co.sss.lms.ct.util.WebDriverUtils.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

/**
 * 結合テスト レポート機能
 * ケース08
 * @author holy
 */
@TestMethodOrder(OrderAnnotation.class)
@DisplayName("ケース08 受講生 レポート修正(週報) 正常系")
public class Case08 {

	/** 前処理 */
	@BeforeAll
	static void before() {
		createDriver();
	}

	/** 後処理 */
	@AfterAll
	static void after() {
		closeDriver();
	}

	@Test
	@Order(1)
	@DisplayName("テスト01 トップページURLでアクセス")
	void test01() {
		// 指定のURLの画面を開く
		goTo("http://localhost:8080/lms");

		//検証
		assertEquals("http://localhost:8080/lms/", webDriver.getCurrentUrl());

		//スクリーンショットを撮影する
		getEvidence(new Object() {
		});
	}

	@Test
	@Order(2)
	@DisplayName("テスト02 初回ログイン済みの受講生ユーザーでログイン")
	void test02() {
		// ログイン情報を入力
		webDriver.findElement(By.name("loginId")).sendKeys("StudentAA01");
		webDriver.findElement(By.name("password")).sendKeys("ItTest2025");

		// ログインボタンをクリック
		webDriver.findElement(By.cssSelector("input[type='submit']")).click();

		// ログアウトボタンが表示されるまで待機
		visibilityTimeout(By.cssSelector("button[onclick*='/lms/logout']"), 20);

		//検証
		assertEquals("http://localhost:8080/lms/course/detail", webDriver.getCurrentUrl());

		//スクリーンショットを撮影する
		getEvidence(new Object() {
		});
	}

	@Test
	@Order(3)
	@DisplayName("テスト03 提出済の研修日の「詳細」ボタンを押下しセクション詳細画面に遷移")
	void test03() {

		// 「提出済み」の行が表示されるまで待機
		visibilityTimeout(
				By.xpath("//tr[.//span[contains(text(),'提出済み')]]"), 20);

		// 「提出済み」と表示されている研修日の行を取得
		WebElement row = webDriver.findElement(
				By.xpath("//tr[.//span[contains(text(),'提出済み')]]"));

		// 該当する行の「詳細」ボタンをクリック
		row.findElement(By.cssSelector("input[type='submit']")).click();

		// セクション詳細画面に遷移するまで待機
		visibilityTimeout(By.cssSelector("form"), 20);

		// 検証
		assertEquals("http://localhost:8080/lms/section/detail",
				webDriver.getCurrentUrl());

		// スクリーンショットを撮影する
		getEvidence(new Object() {
		});
	}

	@Test
	@Order(4)
	@DisplayName("テスト04 「確認する」ボタンを押下しレポート登録画面に遷移")
	void test04() {
		// 「提出済み日報【デモ】を確認する」ボタンが表示されるまで待機
		visibilityTimeout(
				By.xpath("//input[@value='提出済み日報【デモ】を確認する']"), 20);

		// 「提出済み日報【デモ】を確認する」ボタンをクリック
		webDriver.findElement(
				By.xpath("//input[@value='提出済み日報【デモ】を確認する']")).click();

		// レポート登録画面に遷移するまで待機
		visibilityTimeout(By.cssSelector("form"), 20);

		// 検証
		assertEquals("http://localhost:8080/lms/report/regist",
				webDriver.getCurrentUrl());

		// スクリーンショットを撮影する
		getEvidence(new Object() {
		});
	}

	@Test
	@Order(5)
	@DisplayName("テスト05 報告内容を修正して「提出する」ボタンを押下しセクション詳細画面に遷移")
	void test05() {
		// 報告レポート内容を入力
		webDriver.findElement(By.name("contentArray[0]")).clear();
		webDriver.findElement(By.name("contentArray[0]")).sendKeys("今日の内容は不明だった。");

		// 入力後のスクリーンショットを撮影
		getEvidence(new Object() {
		}, "form");

		// 「提出する」ボタンをクリック
		webDriver.findElement(
				By.xpath("//button[@type='submit' and contains(text(),'提出する')]")).click();

		// セクション詳細画面に遷移するまで待機
		visibilityTimeout(By.id("sectionDetail"), 20);

		// 検証
		assertEquals("http://localhost:8080/lms/section/detail?sectionId=1",
				webDriver.getCurrentUrl());

		// 遷移後のスクリーンショットを撮影
		getEvidence(new Object() {
		}, "answer");
	}

	@Test
	@Order(6)
	@DisplayName("テスト06 上部メニューの「ようこそ○○さん」リンクからユーザー詳細画面に遷移")
	void test06() {

		// 「ようこそ」を含むリンクが表示されるまで待機
		visibilityTimeout(By.partialLinkText("ようこそ"), 20);

		// 「ようこそ」を含むリンクをクリック
		webDriver.findElement(By.partialLinkText("ようこそ")).click();

		// ユーザー詳細画面に遷移するまで待機
		visibilityTimeout(By.cssSelector("form"), 20);

		// 検証
		assertEquals("http://localhost:8080/lms/user/detail",
				webDriver.getCurrentUrl());

		// スクリーンショットを撮影
		getEvidence(new Object() {
		});
	}

	@Test
	@Order(7)
	@DisplayName("テスト07 該当レポートの「詳細」ボタンを押下しレポート詳細画面で修正内容が反映される")
	void test07() {    // 該当レポートの行が表示されるまで待機

	    // 「日報【デモ】」の行が表示されるまで待機
	    visibilityTimeout(
	            By.xpath("//tr[td[contains(text(),'日報【デモ】')]]"), 20);

	    // 修正した日報が見つかったか確認する変数
	    boolean found = false;

	    // 「日報【デモ】」を順番に確認
	    List<WebElement> rows = webDriver.findElements(
	            By.xpath("//tr[td[contains(text(),'日報【デモ】')]]"));

	    for (int i = 0; i < rows.size(); i++) {

	        // 該当する日報の行を取得
	        rows = webDriver.findElements(
	                By.xpath("//tr[td[contains(text(),'日報【デモ】')]]"));

	        WebElement row = rows.get(i);

	        // 「詳細」ボタンを取得
	        WebElement detailButton = row.findElement(
	                By.xpath(".//input[@type='submit' and @value='詳細']"));

	        // ボタンを画面中央に表示
	        ((JavascriptExecutor) webDriver).executeScript(
	                "arguments[0].scrollIntoView({block: 'center'});", detailButton);

	        // 「詳細」ボタンをクリック
	        detailButton.click();

	        // レポート詳細画面が表示されるまで待機
	        visibilityTimeout(By.tagName("body"), 20);

	        // 修正した報告内容があるか確認
	        String pageText = webDriver.findElement(By.tagName("body")).getText();

	        if (pageText.contains("今日の内容は不明だった。")) {
	            found = true;
	            break;
	        }

	        // 修正した内容がなければ前の画面に戻る
	        webDriver.navigate().back();

	        // ユーザー詳細画面が表示されるまで待機
	        visibilityTimeout(
	                By.xpath("//tr[td[contains(text(),'日報【デモ】')]]"), 20);
	    }

	    // 修正した報告内容が表示されたことを確認
	    assertTrue(found);

	    // スクリーンショットを撮影
	    getEvidence(new Object() {});
	}

}
