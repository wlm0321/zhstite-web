<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务审核/基本医疗职工参保登记</title>
<odin:head/>
<script type="text/javascript" src="GinsengProtectRegistration.js"></script>
<script type="text/javascript" src="projidQueryStub.js"></script>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="查询"  handler="query"/>
	<odin:buttonForToolBar  text="登记"  handler="register"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/bankCorporateDirectLinkage/ModificationTransferAccountsAction.do?method=ModificationTransferAccounts" method="post">
	
<odin:groupBox title="查询信息">
  <table border="0" width="100%" cellpadding="0" cellspacing="0">
   <tr>
     <odin:textEdit property="projid" label="统一办件编码" required="true"/>
   </tr>
  </table>
 </odin:groupBox>
  
  <odin:groupBox title="登记信息">
  
	  <table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:textEdit property="aab301" label="参保地统筹区编码" required="true"/>
			 <odin:textEdit property="bab010" label="统一社会信用代码" required="false"/>
			 </tr>
		    <tr>
		     <odin:select property="bac133" label="参保人员类型" data="['1','职工'],['2','灵活就业']" size="21" required="true"/>	
		  	 <odin:select property="bac134" label="业务类型" data="['1','参续保'],['2','停保'],['3','退保'],['4','在职转退休']" size="21" required="true"/>
		    </tr>
		   <tr>
			 <odin:select property="bac161" label="是否中国内地" data="['1','中国内地'],['2','非中国内地']" size="21" required="true"/>
		  	 <odin:textEdit property="bae040" label="经办人" required="false"></odin:textEdit> 
		   </tr>
		   <tr>
			 <odin:textEdit property="bae041" label="经办人手机号码" required="false"></odin:textEdit>
			 <odin:textEdit property="bae042" label="经办人身份证号" required="false"></odin:textEdit>
		   </tr>
		   <tr>
			 <odin:select property="bke330" label="中国内地人士参续保申报方式" data="['1','零星报销'],['2','批量申报']" size="21" required="false"/>
			 <odin:textEdit property="aac002" label="参保人证件号码" required="false"></odin:textEdit>
		   </tr>
		    <tr>
			 <odin:textEdit property="aac003" label="参保人姓名" required="false"></odin:textEdit>
			 <odin:textEdit property="aac058" label="参保人证件类型" required="false"></odin:textEdit>
		   </tr>
		   <tr>
			 <odin:textEdit property="aae005" label="参保人手机号码" required="false"></odin:textEdit>
		   </tr>
	   </table>
  
  </odin:groupBox>
  
  <odin:groupBox title="灵活就业人员参续保信息">
  
	  <table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:textEdit property="aae006L" label="通讯地址" required="false"/>
			 <odin:textEdit property="aac012L" label="人员身份" required="true"/>
			</tr>
		   <tr>
			  <odin:select property="ls_ds1" label="参保险种列表" data="['310','职工基本医疗保险'],['510','生育保险'],['370','企业医疗补充保险']" size="21" required="true"/>
			 <odin:textEdit property="bkc124L" label="申报工资（基数）" required="true"/>
			</tr>
	   </table>
  
  </odin:groupBox>
  
  <odin:groupBox title="灵活就业人员停保信息">
  
	  <table border="0" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:dateEdit property="bac130" label="停保时间" required="false"/>
			</tr>
	   </table>
  
  </odin:groupBox>
  
  <odin:groupBox title="退保信息（职工和灵活就业）">
  
	  <table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:dateEdit property="aae138T" label="死亡日期" required="false"/>
			 <odin:select property="aae160T" label="退保类型" data="['1','出国'],['2','死亡'],['3','其他']" size="21" required="true"/>
			</tr>
	   </table>
  
  </odin:groupBox>

   <odin:groupBox title="职工参续保信息（非中国内地人士）">
  
	  <table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:textEdit property="aae006F" label="通讯地址" required="false"/>
		     <odin:textEdit property="aac026F" label="所在部门" required="false"/>
			</tr>
			<tr>
		     <odin:select property="aac012F" label="人员身份" data="['1','企业在职'],['2','公务员在职'],['3','参照公务员在职'],['4','事业在职'],['5','机关事业编外在职'],['6','灵活就业人员'],['7','其他']" size="21" required="true"/>
		     <odin:textEdit property="aac161F" label="国籍" required="true"/>
			</tr>
			<tr>
		     <odin:select property="ls_ds1F" label="参保险种列表" data="['310','职工基本医疗保险'],['510','生育保险'],['370','企业医疗补充保险']" size="21" required="true"/>
		     <odin:textEdit property="bkc124F" label="申报工资（基数）" required="true"/>
			</tr>
			<tr>
		     <odin:select property="bac132F" label="是否补缴" data="['0','否'],['1','是']" size="21" required="true"/>
		     <odin:dateEdit property="bac121F" label="补缴开始年月" required="false"/>
			</tr>
			<tr>
		     <odin:dateEdit property="bac122F" label="补缴结束年月" required="false"/>
		     <odin:select property="aac004F" label="性别" data="['1','男'],['2','女'],['3','未说明的性别']" size="21" required="true"/>
			</tr>
			<tr>
			 <odin:dateEdit property="aac006F" label="出生日期" required="true"/>
			</tr>
	   </table>
  
  </odin:groupBox>
  
  <odin:editgrid property="grid1" autoFill="false" title="职工参续保信息（中国内地人士），批量模式" width="778" height="400">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aac002" />
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aac058" />
		<odin:gridDataCol name="aae005" />
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="aac026" />
		<odin:gridDataCol name="aac012" />
		<odin:gridDataCol name="bae141" />
		<odin:gridDataCol name="bkc124"/>
	    <odin:gridDataCol name="bac132" />
	    <odin:gridDataCol name="bac121" />
		<odin:gridDataCol name="bac122" isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
		<odin:gridColumn  header="参保人证件号码" dataIndex="aac002" width="80"/>
	  	<odin:gridColumn  header="参保人姓名" dataIndex="aac003" width="60"/>
	  	<odin:gridColumn  header="参保人证件类型" dataIndex="aac058" width="120"/>
	  	<odin:gridColumn  header="参保人手机号码" dataIndex="aae005" width="150"/>
	  	<odin:gridColumn  header="通讯地址" dataIndex="aae006" width="150"/>
		<odin:gridColumn  header="所在部门" dataIndex="aac026" width="80"/>
		<odin:gridColumn  header="人员身份" dataIndex="aac012"  width="80"/>
		<odin:gridColumn  header="参保险种代码列表" dataIndex="bae141" width="80"/>
		<odin:gridColumn  header="申报工资" dataIndex="bkc124" width="80"/>
	 	<odin:gridColumn  header="是否补缴" dataIndex="bac132" width="80"/>
	 	<odin:gridColumn  header="补缴开始年月" dataIndex="bac121" width="60"/>
		<odin:gridColumn  header="补缴结束年月" dataIndex="bac122" width="60" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
		        data:[]
		    }
	</odin:gridJsonData>		
	</odin:editgrid>
	
	<odin:groupBox title="职工参续保信息（中国内地人士），零星模式">
  
	  <table border="0" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:textEdit property="aac002Z" label="参保人证件号码" required="true"/>
		     <odin:textEdit property="aac003Z" label="参保人姓名" required="true"/>
			</tr>
			<tr>
		     <odin:textEdit property="aac058Z" label="参保人证件类型" required="true"/>
		     <odin:textEdit property="aae005Z" label="参保人手机号码" required="true"/>
			</tr>
			<tr>
		     <odin:textEdit property="aae006Z" label="通讯地址" required="false"/>
		     <odin:textEdit property="aac026Z" label="所在部门" required="false"/>
			</tr>
			<tr>
		     <odin:select property="aac012Z" label="人员身份" data="['1','企业在职'],['2','公务员在职'],['3','参照公务员在职'],['4','事业在职'],['5','机关事业编外在职'],['6','灵活就业人员'],['7','其他']" size="21" required="true"/>
		     <odin:textEdit property="ls_ds1Z" label="参保险种代码列表" required="false"/>
			</tr>
			<tr>
		     <odin:textEdit property="bkc124Z" label="申报工资" required="true"/>
		     <odin:select property="bac132Z" label="是否补缴" data="['0','否'],['1','是']" size="21" required="true"/>
			</tr>
			<tr>
			 <odin:dateEdit property="bac121Z" label="补缴开始年月" required="false"/>
			 <odin:dateEdit property="bac122Z" label="补缴结束年月" required="false"/>
			</tr>
	   </table>
  
  </odin:groupBox>
  
  <odin:editgrid property="grid2" autoFill="false" title="职工停保信息，支持批量" width="778" height="400">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aac002" />
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="bac130" isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
		<odin:gridColumn  header="参保人证件号码" dataIndex="aac002" width="80"/>
	  	<odin:gridColumn  header="参保人姓名" dataIndex="aac003" width="60"/>
		<odin:gridColumn  header="停保时间" dataIndex="bac130" width="60" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
		        data:[]
		    }
	</odin:gridJsonData>		
	</odin:editgrid>
	
	<odin:groupBox title="职工参续保信息（中国内地人士），零星模式">
  
	  <table border="0" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:select property="aac004ZX" label="性别" data="['1','男'],['2','女'],['3','未说明的性别']" size="21" required="true"/>
		     <odin:textEdit property="aac005ZX" label="民族" required="true"/>
			</tr>
			<tr>
		     <odin:dateEdit property="aac006ZX" label="出生日期" required="true"/>
		     <odin:dateEdit property="aac007ZX" label="参加工作日期" required="true"/>
			</tr>
			<tr>
		     <odin:textEdit property="aae006ZX" label="通讯地址" required="true"/>
		     <odin:textEdit property="aic161ZX" label="离退休类别" required="true"/>
			</tr>
			<tr>
		     <odin:dateEdit property="aic162ZX" label="离退休时间" required="true"/>
		     <odin:textEdit property="aae200ZX" label="视同缴费月数" required="true"/>
			</tr>
			<tr>
		     <odin:textEdit property="bic130ZX" label="中断缴费月数" required="true"/>
		     <odin:textEdit property="aic169ZX" label="退休金数额" required="true"/>
			</tr>
			<tr>
			 <odin:dateEdit property="aic160ZX" label="退休金发放时间" required="true"/>
			 <odin:textEdit property="bab010ZX" label="统一社会信用代码" required="true"/>
			</tr>
			<tr>
			 <odin:textEdit property="aab004ZX" label="单位名称" required="true"/>
			 <odin:textEdit property="ac06list" label="中断明细列表" required="false"/>
			</tr>
	   </table>
  
  </odin:groupBox>

</odin:form>
</odin:base>
</body>
</html>

