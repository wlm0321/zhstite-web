<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib tagdir="/WEB-INF/tags" prefix="tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title></title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearparameter/yearPara.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearparameter/getYearStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/yearparameter/getYearOneStub.js"></script>
</head>
<body>
<odin:base>
<odin:form action="com/insigma/siis/local/module/common/yearparameter/SaveAction.do?method=save" method="post">
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="刷新" handler="getYearAll"/>
	<odin:buttonForToolBar  text="清屏" handler="reset"/>
	<odin:buttonForToolBar  text="新增" handler="add"/>
	<odin:buttonForToolBar  text="保存" isLast ="true" handler="save"/>
</odin:toolBar>

<odin:groupBox title="编辑年度信息:">	
	<table align="center" width="100%" >
	<odin:tabLayOut/>
		<tr>
			<odin:select property="eaa024" label ="年度类别:"  value = "10" codeType="EAA024"/>
			<odin:textEdit property="eaz074" label="年度ID:"  value = "0" colspan="6"  required="true" disabled="true" invalidText="请输入开户名称"/>
		</tr>
		<tr>
			<odin:numberEdit property="aae001" label="年度:" required="true"  invalidText="请输入帐号"/>
			<odin:numberEdit property="aae041" label="起始年月:" required="true"/>
			<odin:numberEdit property="aae042" label="结束年月:" required="true"/>
		</tr>
	</table>
</odin:groupBox>
</odin:form>
<odin:gridSelectColJs name="eaa024" codeType="eaa024" ></odin:gridSelectColJs>

<odin:grid property="aa03" height="300" title="年度信息列表------请双击编辑年度信息" rowDbClick="doRowDClick" >
<odin:gridDataModel >
  <odin:gridDataCol name="eaz074"/>
  <odin:gridDataCol name="eaa024" />
  <odin:gridDataCol name="aae001" />
  <odin:gridDataCol name="aae041" />
  <odin:gridDataCol name="aae042" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
  <odin:gridColumn id="yes" header="年度ID" dataIndex="eaz074"/>
 <odin:gridColumn header="年度类型" width ="100" dataIndex="eaa024" codeType="EAA024" editor="select"/>
  <odin:gridColumn header="年度" width="50" dataIndex="aae001" />
  <odin:gridColumn header="起始年月" width ="50" dataIndex="aae041"  />
  <odin:gridColumn  header="结束年月" dataIndex="aae042" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
 []
</odin:griddata>		
</odin:grid>


</odin:base>
<odin:response onSuccess="doSuccess"/>
</body>
</html>

