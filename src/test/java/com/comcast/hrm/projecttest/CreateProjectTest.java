package com.comcast.hrm.projecttest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.comcar.hrm.objectrepositoryutility.CommonElements;
import com.comcar.hrm.objectrepositoryutility.CreateProjectPage;
import com.comcar.hrm.objectrepositoryutility.HomePage;
import com.comcar.hrm.objectrepositoryutility.ProjectsPage;
import com.comcasr.hrm.baseclassutility.BaseClass;
import com.comcast.hrm.generic.fileutility.ExcelUtility;

@Listeners(com.comcast.hrm.listenerimplementation.LIstenerImplementation.class)
public class CreateProjectTest extends BaseClass{ 
	@Test
	public void createProj1() throws EncryptedDocumentException, IOException, InterruptedException
	{		
		HomePage hp = new HomePage(driver);
		hp.getProjectsLink().click();
		ExcelUtility excutil = new ExcelUtility();
		String projectName = excutil.getDataFromExcel("proj", 1, 0);
		String managerName = excutil.getDataFromExcel("proj", 1, 1);
		String projectStatus = excutil.getDataFromExcel("proj", 1, 2);
		
		ProjectsPage projp = new ProjectsPage(driver);	
		projp.getCreateProjBtn().click();
		
		CreateProjectPage crprojp = new CreateProjectPage(driver);
		crprojp.createProject(projectName, managerName, driver, projectStatus);
		
		CommonElements ce = new CommonElements(driver);
		boolean projCreated = ce.verifyProjCtn(projectStatus);
		
		Assert.assertEquals(projCreated, false);
		
	}
	
	@Test
	public void createProj2() throws EncryptedDocumentException, IOException, InterruptedException
	{		
		HomePage hp = new HomePage(driver);
		hp.getProjectsLink().click();
		ExcelUtility excutil = new ExcelUtility();
		String projectName = excutil.getDataFromExcel("proj", 1, 0);
		String managerName = excutil.getDataFromExcel("proj", 1, 1);
		String projectStatus = excutil.getDataFromExcel("proj", 1, 2);
		
		ProjectsPage projp = new ProjectsPage(driver);	
		projp.getCreateProjBtn().click();
		
		CreateProjectPage crprojp = new CreateProjectPage(driver);
		String updatedProjName = crprojp.createProject(projectName, managerName, driver, projectStatus);
		
		System.out.println(updatedProjName);
		CommonElements ce = new CommonElements(driver);
		boolean projCreated = ce.verifyProjCtn(updatedProjName);	
		Assert.assertEquals(projCreated, false,"Project created"); 
//				
		//Delete the Project
		ProjectsPage projpage = new ProjectsPage(driver);
		//Thread.sleep(10000);
		projpage.deleteTheProj(driver, "Search by Project Name", updatedProjName);
		
		//Verify the deleted Project
		boolean isDeleted = projpage.verifyProjectDeleted(driver, updatedProjName);
		Assert.assertEquals(isDeleted, true,"is deleted");
		
//		
	}
}
