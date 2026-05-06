<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>上传企业职工退休人员信息</title>
<odin:head/>

<script type="text/javascript" src="getBenefitInfoStub.js"></script>
<script type="text/javascript" src="uploadBenefit.js"></script>



<odin:MDParam></odin:MDParam>
</head>

<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/bzdupload/SaveAction.do?method=save" method="post">

<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区" />
	<odin:fill />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="上传(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<table width="98%" align="center" >      
  <tr>
	 <td>
	   <odin:groupBox title="基本信息" >
		   <table width="100%"  cellpadding="0" cellspacing="0" >
		   		<odin:tabLayOut/>
		   		<tr>		
		   			<odin:hidden property="aac001" />	
		   			<odin:hidden property="aae135" />
		   			<odin:hidden property="aaz001" />
		   			<odin:hidden property="gridData"/>	
					<odin:textEdit property="aac002" label="社会保障号" width="120" />
					<odin:textEdit property="aac003" label="姓名"  width="120"/>
					<odin:textEdit property="aae199" label="退休时所在单位" width="120"/>
				</tr>
				<tr>
					<odin:select property="aic161" label="离退休类别" width="120" readonly="true" codeType="AIC161"/>
					<odin:textEdit property="aic162str" label="离退休日期" width="120"/>
					<odin:textEdit property="eae007" label="待遇享受开始年月" width="120"/>
				</tr>   					
		    </table>
		</odin:groupBox>
	 </td>
  </tr>
  
  <tr>
	 <td>
	   <odin:groupBox title="过渡期信息" >
		   <table width="100%"  cellpadding="0" cellspacing="0" >
		   		<odin:tabLayOut/>
		   		<tr>		
					<odin:textEdit property="aae041g" label="过渡期开始时间" width="120" readonly="true" />
					<odin:textEdit property="aae042g" label="过渡期结束时间"  width="120" readonly="true" />
					<odin:textEdit property="aae019g" label="过渡期金额" width="120" readonly="true" />
					
				</tr>				
				<tr><odin:select property="bic111" label="计发标志" width="160" required="true" codeType="BIC111"/></tr>
		    </table>
		</odin:groupBox>
	 </td>
  </tr>
  
  
  
  <tr>
	 <td>		
   		<odin:editgrid  property="grid1" title="待遇项目明细" autoFill="false"  width="773" height="300" >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaa037"/>
			  	<odin:gridDataCol name="aaa036"/>
			  	<odin:gridDataCol name="aaa085"/>	
			  	<odin:gridDataCol name="aae019"/>	
			  	<odin:gridDataCol name="aae041"/>
			  	<odin:gridDataCol name="aae042"/>		
				<odin:gridDataCol name="bac062"/>
			  	<odin:gridDataCol name="bac063" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>	
		    	<odin:gridRowNumColumn />
		    	<odin:gridColumn  header="待遇项目名称" dataIndex="aaa037" edited="false" width="100"/>
				<odin:gridColumn  header="待遇项目代码" dataIndex="aaa036" edited="false" width="100"/>
				<odin:gridColumn  header="定期待遇标志" dataIndex="aaa085" edited="false" width="100"/>
				<odin:gridColumn  header="金额" dataIndex="aae019" edited="false" width="80"/>
				<odin:gridColumn  header="开始年月" dataIndex="aae041" edited="false" width="100"/>
				<odin:gridColumn  header="终止年月" dataIndex="aae042" edited="false" width="100"/>
				<odin:gridColumn  header="补发月数" dataIndex="bac062" edited="false" width="80"/>
			  	<odin:gridColumn  header="补发金额" dataIndex="bac063" edited="false" width="80" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>{data:[]}</odin:gridJsonData>
		</odin:editgrid>	
	 </td>
   </tr>
</table>
</odin:form>
</odin:base>
</body>
</html>

