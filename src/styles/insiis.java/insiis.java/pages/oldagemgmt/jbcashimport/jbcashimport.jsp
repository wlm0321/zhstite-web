<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearparameter/jbcashimport.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearparameter/getYearStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearparameter/getYearOneStub.js"></script>
<script type="text/javascript" src="jbcashimport.js"></script>
<script type="text/javascript" src="getyearStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="com/insigma/siis/local/module/oldagemgmt/jbcashimport/SaveAction.do?method=save" method="post">
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询" handler="query"/>
	<odin:buttonForToolBar  text="清屏" handler="reset"/>
	<odin:buttonForToolBar  text="保存" isLast ="true" handler="save"/>
</odin:toolBar>

<odin:groupBox title="编辑年度信息:">	
	<table align="center" width="100%" >
	<odin:tabLayOut/>
		<tr>
			<odin:select property="aaz289" label ="缴费档次:"   required="true" codeType="aaz289" filter="aaa102 in(1201,1202,1203,1204)"  size="22"/>
			<odin:select property="aac013" label="户籍性质:"   required="true" codeType="aac013" size="10" />
			<odin:textEdit property="eaa021" label="所属年度" required="ture" maxlength="4" size="15"/> 
			<odin:textEdit property="aic020" label="缴费金额" required="ture" size="15"/> 
			
		</tr>
		<tr>
			<odin:textEdit property="eaa022" label="年限补贴" required="ture" size="15"/> 
			<odin:textEdit property="eaa023" label="缴费补贴" required="ture" size="15"/> 
			<odin:textEdit property="eaa024" label="统筹基金" required="ture" size="15"/> 
			<odin:textEdit property="eaa025" label="补贴(5%)" required="ture" size="15"/> 
		</tr>
		<odin:hidden property="aaz136"/>
	</table>
</odin:groupBox>
</odin:form>
<odin:gridSelectColJs name="aac013" codeType="aac013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="aaz289" ></odin:gridSelectColJs>

<odin:grid property="aa03" height="300" title="年度信息列表------请双击编辑年度信息" rowDbClick="doRowDClick" >
<odin:gridDataModel >
  <odin:gridDataCol name="aaz136"/>
  <odin:gridDataCol name="aaz289"/>
  <odin:gridDataCol name="aac013"/>
  <odin:gridDataCol name="eaa021"/>
  <odin:gridDataCol name="eaa022"/>
  <odin:gridDataCol name="eaa023" />
  <odin:gridDataCol name="eaa024" />
  <odin:gridDataCol name="eaa025" />
  <odin:gridDataCol name="aic020" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="id" dataIndex="aaz136" hidden="true"/>
  <odin:gridColumn header="缴费档次" width ="100" dataIndex="aaz289" codeType="AAZ289" editor="select"/>
  <odin:gridColumn header="户籍信息" width="50" dataIndex="aac013" codeType="AAZ289" editor="select"/>
  <odin:gridColumn header="所属年度" width="50" dataIndex="eaa021" />
  <odin:gridColumn header="缴费年限补贴(1.5%)" width="50" dataIndex="eaa022" />
  <odin:gridColumn header="缴费补贴(1.5%)" width="50" dataIndex="eaa023" />
  <odin:gridColumn header="财政补贴统筹基金(2%)" width="50" dataIndex="eaa024" />
  <odin:gridColumn header="财政补贴(5%)" width ="50" dataIndex="eaa025"  />
  <odin:gridColumn  header="缴费基数" dataIndex="aic020" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
 []
</odin:griddata>		
</odin:grid>
<script>
	Ext.onReady(function(){
  document.all.aaz136.value= 0;
		
	});
</script>

</odin:base>
<odin:response onSuccess="doSuccess"/>
</body>
</html>

