<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>基金款项</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="founditem.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="loadStub.js"></script>
</head>
<body>
<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询" handler="getQuery" />
	<odin:buttonForToolBar  text="保存" handler="getSave" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/founditem/SaveAndUpdateAction.do?method=saveAndUpdate" method="post">
<odin:groupBox title="基金款项维护"> 
  <odin:hidden property="flag" value="0"/>
  <table>
  	<tr>
  	<odin:select property="aaa007" editor="false" codeType="AAA007" label="基金类别" 
  	size="40" required="false" />
  	<odin:textEdit property="aaa157" label="基金款项代码" size="30" required="true" invalidText="基金款项代码不能为空"  />
  	</tr>
  	<tr>
  	<odin:textEdit property="aad006" colspan="4" label="基金款项名称" size="90" required="true" invalidText="基金款项名称不能为空"  />
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aaa007" codeType="AAA007" ></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="aa16list"  title="基金款项信息" width="800"
			height="500" applyTo="div_grid1"  rowDbClick="doRowDClick"  >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaa157" />
				<odin:gridDataCol name="aaa007" />
				<odin:gridDataCol name="aad006" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="基金类别"  width="70" dataIndex="aaa007" 
				codeType="AAA007" editor="select" edited="false" />
				<odin:gridColumn  header="基金款项代码" align="center"
					width="45" dataIndex="aaa157" />
				<odin:gridColumn  header="基金款项名称" 
					width="150" dataIndex="aad006" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
</odin:base>

</body>
</html>

