 <%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务审核/灵活就业人员停保</title>  
<odin:head/>
<script type="text/javascript" src="FlexibleStop.js"></script>
<script type="text/javascript" src="flexibleQueryStub.js"></script>
<script type="text/javascript" src="projidQueryStub.js"></script>
</head> 
<body>
<odin:base> 
<odin:MDParam></odin:MDParam>
<odin:floatDiv property="floatToolBar"></odin:floatDiv>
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
<odin:form action="/com/insigma/siis/local/module/task/flexible/AuditAction.do?method=audit" method="post">
<odin:hidden property="bjjg"/>		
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
			 <odin:textEdit property="bab010" label="统一社会信用代码" required="false"/>
			 </tr>
		    <tr>
		     <odin:select property="bac133" label="参保人员类型" data="['1','职工'],['2','灵活就业']" size="21" required="true"/>	
		  	 <odin:select property="bac134" label="业务类型" data="['1','参续保'],['2','停保'],['3','退保'],['4','在职转退休']" size="21" required="true"/>
		    </tr>
		   <tr>
			 <odin:select property="bac161" label="是否中国内地" data="['1','中国内地'],['2','非中国内地']" size="21" required="false"/>
		  	 <odin:textEdit property="bae040" label="经办人" required="false"></odin:textEdit> 
		   </tr>
		   <tr>
			 <odin:textEdit property="bae041" label="经办人手机号码" required="false"></odin:textEdit>
			 <odin:textEdit property="bae042" label="经办人身份证号" required="false"></odin:textEdit>
		   </tr>
		   <tr>
			 <odin:textEdit property="aac003" label="参保人姓名" required="false"></odin:textEdit>
			 <odin:textEdit property="aac058" label="参保人证件类型" required="false"></odin:textEdit>
		   </tr>
		   <tr>
			 <odin:textEdit property="aae005" label="参保人手机号码" required="false"></odin:textEdit>
			 <odin:textEdit property="aac002" label="参保人证件号码" required="false"></odin:textEdit>
		   </tr>
		   
	   </table>
 
  </odin:groupBox>
   
  <odin:editgrid property="grid1" pageSize="200" autoFill="false" title="待办事项信息" cellDbClick="paddingData" width="778" height="400" >
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="projid"/>
		<odin:gridDataCol name="aab301"/>
		<odin:gridDataCol name="bab010"/>
		<odin:gridDataCol name="bac133"/>
		<odin:gridDataCol name="bac134"/>
		<odin:gridDataCol name="bae040"/>
		<odin:gridDataCol name="bae041"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aac002"/>
		<odin:gridDataCol name="aac058"/>
		<odin:gridDataCol name="aae005"/>
		<odin:gridDataCol name="bac130" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	<odin:gridRowNumColumn />
		<odin:gridColumn  header="统一办件编码" dataIndex="projid" width="150" />
	  	<odin:gridColumn  header="参保地统筹区编码" dataIndex="aab301" width="100" />
	  	<odin:gridColumn  header="统一社会信用代码" dataIndex="bab010" width="100" />
	  	<odin:gridColumn  header="参保人员类型" dataIndex="bac133" width="100" />
	  	<odin:gridColumn  header="业务类型" dataIndex="bac134" width="100" />
	  	<odin:gridColumn  header="经办人" dataIndex="bae040" width="100" />
	  	<odin:gridColumn  header="经办人手机号码" dataIndex="bae041" width="100" />
	  	<odin:gridColumn  header="参保人姓名" dataIndex="aac003" width="100" />
	  	<odin:gridColumn  header="参保人证件号码" dataIndex="aac002" width="200" />
	  	<odin:gridColumn  header="参保人证件类型" dataIndex="aac058" width="100" />
	  	<odin:gridColumn  header="参保人手机号码" dataIndex="aae005" width="100" />
		<odin:gridColumn  header="停保时间" dataIndex="bac130" width="100" isLast="true" />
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

