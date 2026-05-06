<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务审核/灵活就业人员参续保（零星模式）</title>
<odin:head/>
<script type="text/javascript" src="FlexibleEmploymentInsured.js"></script>
<script type="text/javascript" src="queryFlexibleStub.js"></script>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核通过"  handler="register"/>
	<odin:buttonForToolBar  text="作废办结"  handler="cancellation"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/task/ginsengprotectregistration/StaffRegisterAction.do?method=staffRegister" method="post">
<odin:hidden property="aac001" />
<odin:hidden property="bjjg" />
<odin:groupBox title="查询信息">
  <table border="0" width="100%" cellpadding="0" cellspacing="0">
   <tr>
		<odin:select property="aab301" label="参保地统筹区" data="['330402','南湖区'],['330411','秀洲区']" size="21" required="true"  onchange="query"/>
   </tr>
   
  </table>
 </odin:groupBox>
  
  <odin:groupBox title="登记信息">
   
	  <table border="0"align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <odin:textEdit property="projid" label="统一办件编码" required="true"/>
			 <odin:textEdit property="bab010" label="统一社会信用代码" required="true"/>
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
			 <odin:textEdit property="aac002" label="参保人证件号码" required="true"></odin:textEdit>
		   </tr>
		    <tr>
			 <odin:textEdit property="aac003" label="参保人姓名" required="false"></odin:textEdit>
			 <odin:select property="aac058" label="参保人证件类型" required="false" data="['31','身份证'],['32','军官证'],['33','外国人护照']"/>
		   </tr>
		   <tr>
			 <odin:textEdit property="aae005" label="参保人手机号码" required="false"></odin:textEdit>
		  	 <odin:textEdit property="aae006" label="通讯地址" required="false"/>
		   </tr>
		   <tr>
		     <odin:textEdit property="bkc124" label="申报工资(基数)" required="true"/>
		     <odin:select property="bac132" label="是否补缴" data="['0','否'],['1','是']" size="21" required="true"/>
			</tr>
			<tr>
			 <odin:dateEdit property="bac121" label="补缴开始年月" required="false"/>
			 <odin:dateEdit property="bac122" label="补缴结束年月" required="false"/>
			</tr>
	   </table>
  
  </odin:groupBox>
  
  <odin:editgrid property="grid1" autoFill="false" title="职工参续保信息列表（中国内地人士）"  cellDbClick="paddingData" width="778" height="400">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="projid" />
		<odin:gridDataCol name="aac001" />
		<odin:gridDataCol name="aac002" />
		<odin:gridDataCol name="aac003" />
		<odin:gridDataCol name="aae005" />
		<odin:gridDataCol name="aab301" />
		<odin:gridDataCol name="bab010" />
		<odin:gridDataCol name="aae006" />
		<odin:gridDataCol name="bkc124" />
	    <odin:gridDataCol name="bac132" />
	    <odin:gridDataCol name="bac121" />
		<odin:gridDataCol name="bac122" />
		<odin:gridDataCol name="bac133" />
	    <odin:gridDataCol name="bac134" />
	    <odin:gridDataCol name="bac161" />
	    <odin:gridDataCol name="bae040" />
	    <odin:gridDataCol name="bae041" />
	    <odin:gridDataCol name="bae042"/>
	    <odin:gridDataCol name="bke330" />
	    <odin:gridDataCol name="aac058" isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
		<odin:gridColumn  header="统一办件编码" dataIndex="projid" width="150"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>
		<odin:gridColumn  header="参保人证件号码" dataIndex="aac002" width="150"/>
	  	<odin:gridColumn  header="参保人姓名" dataIndex="aac003" width="80"/>
	  	<odin:gridColumn  header="参保人手机号码" dataIndex="aae005" width="120"/>
		<odin:gridColumn  header="参保地统筹区编码" dataIndex="aab301" width="120"/>
		<odin:gridColumn  header="统一社会信用代码" dataIndex="bab010" width="150"/>
	  	<odin:gridColumn  header="通讯地址" dataIndex="aae006" width="150"/>
		<odin:gridColumn  header="申报工资（基数）" dataIndex="bkc124" width="80" hidden="true"/>
	 	<odin:gridColumn  header="是否补缴" dataIndex="bac132" width="80" hidden="true"/>
	 	<odin:gridColumn  header="补缴开始年月" dataIndex="bac121" width="60" hidden="true"/>
		<odin:gridColumn  header="补缴结束年月" dataIndex="bac122" width="60" hidden="true"/>
		<odin:gridColumn  header="参保人员类型" dataIndex="bac133" width="80" hidden="true"/>
		<odin:gridColumn  header="业务类型" dataIndex="bac134" width="80" hidden="true"/>
		<odin:gridColumn  header="是否中国国籍" dataIndex="bac161" width="100" hidden="true"/>
		<odin:gridColumn  header="经办人" dataIndex="bae040" width="80"/>
		<odin:gridColumn  header="经办人手机号码" dataIndex="bae041" width="120" hidden="true"/>
		<odin:gridColumn  header="经办人身份证号" dataIndex="bae042" width="150" hidden="true"/>
		<odin:gridColumn  header="中国内地人士参续保申报方式" dataIndex="bke330" width="80" hidden="true"/>
		<odin:gridColumn  header="参保人证件类型" dataIndex="aac058" width="80" hidden="true" isLast="true"/>
	
	</odin:gridColumnModel>
	<odin:gridJsonData>
	        {
		        data:[]
		    }
	</odin:gridJsonData>		
	</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>

