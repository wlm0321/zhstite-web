<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>年度政策参数管理</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearpolicypara/YearPolParMgmt.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearpolicypara/getAa02InfoStub.js"></script>
</head>

<body>
<odin:base>
<odin:form action="com/insigma/siis/local/module/common/yearpolicypara/SaveAction.do?method=save" method="post">
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏" handler="reset"/>
	<odin:buttonForToolBar  text="查询" handler="getAa02"/>
	<odin:buttonForToolBar  text="新增" handler="add"/>
	<odin:buttonForToolBar isLast="true" text="保存"  handler="Save"/>
</odin:toolBar>

<odin:groupBox title="年度政策参数">
	<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut />
		<tr>
			<odin:select property="eaa022" label="参数类型" codeType="EAA022" width="260" colspan="4"/>
			<odin:hidden property="eaz072" value="0"/>
		</tr>
		<tr>
			<odin:textEdit property="aaa027" label="统筹区编码"  />
			<odin:dateEdit property="eaa021" format="Ym" label="启动年月" />
			<odin:textEdit property="eaa023" label="参数值"  /> 
		</tr>
	</table>
</odin:groupBox>		
</odin:form>

<odin:gridSelectColJs name="eaa022" codeType="eaa022" ></odin:gridSelectColJs>

<odin:grid property="aa02"  width="786" height="360"  title="年度政策参数信息列表------请双击编辑信息" rowDbClick="doRowDClick">
<odin:gridDataModel>
  <odin:gridDataCol name="eaz072" />
  <odin:gridDataCol name="aaa027" />
  <odin:gridDataCol name="eaa022" />  
  <odin:gridDataCol name="eaa021"/>
  <odin:gridDataCol name="eaa023" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  id="yes" header="年度参数ID" hidden="true" width="150" dataIndex="eaz072"  />
  	  <odin:gridColumn  header="统筹区编码" width="100" dataIndex="aaa027"  />
	  <odin:gridColumn  header="参数类型" width="250" dataIndex="eaa022" codeType="EAA022" editor="select"/>
	  <odin:gridColumn  header="启动年月" width="150" dataIndex="eaa021"  />
	  <odin:gridColumn  header="参数值"  width="150" dataIndex="eaa023" isLast="true" /> 
</odin:gridColumnModel>
<odin:griddata>
{
	data:[]
}
</odin:griddata>		
</odin:grid>
<script>
	Ext.onReady(function(){
		if(MDParam.param1=='sy'){
			odin.loadDataForSelectStore('eaa022','EAA022',null, ' aaa102 in (12,132)');
		}
	});
</script>
</odin:base>
</body>
</html>

