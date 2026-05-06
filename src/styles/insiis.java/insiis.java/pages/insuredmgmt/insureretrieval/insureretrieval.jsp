<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老恢复</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="insureretrieval.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="checkInsureStub.js"></script>

</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/insureretrieval/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
	<tags:ShortcutKey/>	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>
	
	
	
<table width="100%" >  
	<tr>
    <td>
	    <odin:groupBox title="账户信息"> 
	      <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="aic334"  label="统筹基金额" required="true"   value="0" size="8"/>   
		         <odin:textEdit property="eac028"  label="基本养老保险基金个账总额" required="true"  value="0" size="8"/>	    
			   </tr>	
			   <tr>
		<odin:hidden property="aac001_1"/>
		<odin:hidden property="eac001_1"/>
			<odin:hidden property="aac003"/>
								<odin:hidden property="aae135_1"/>
							<odin:hidden property="aaa121"/>
			   </tr>		   			   		   			      		   			   
		  </table>	 	    	    
	    </odin:groupBox>    
    </td>
</tr>
</table>



<odin:toolBar property="btnToolBar">
	<odin:textForToolBar text="缴费工资档案(年份从小到大一行一行增加)" />
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="doAdd" />
	<odin:buttonForToolBar text="减少" handler="doCancel" isLast="true" />
</odin:toolBar>
<odin:editgrid property="accountin" width="784" height="320" topBarId="btnToolBar" autoFill="false"  >
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae041" />
				<odin:gridDataCol name="aae042" />
				<odin:gridDataCol name="aae180" />
				<odin:gridDataCol name="aab001" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="单位编码" width="80" dataIndex="aab001" renderer="gridEdit" editor="text" edited="true"  />
				<odin:gridColumn header="应缴开始时间" width="80" dataIndex="aae041" renderer="gridEdit" edited="true" editor="text"  selectOnFocus="true" />
				<odin:gridColumn header="应缴结束时间" width="80" dataIndex="aae042"  renderer="gridEdit" edited="true" editor="text"  selectOnFocus="true"/>
				<odin:gridColumn header="月缴费基数" width="80" dataIndex="aae180"  renderer="gridEdit" selectOnFocus="true" edited="true" editor="text" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
</odin:editgrid>
	

	
	
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){

	 document.all.aaa121.value='A21004';
});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

