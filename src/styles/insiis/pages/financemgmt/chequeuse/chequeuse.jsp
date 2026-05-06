<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>支票用途信息定义</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="chequeuse.js"></script>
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
<odin:form   action="/com/insigma/siis/local/module/financemgmt/chequeuse/SaveAndUpdateAction.do?method=saveAndUpdate" method="post">
<odin:groupBox title="支票用途信息定义维护"> 
	<odin:hidden property="ead133" />
  <table>
  	<tr>
  	<odin:select property="aaa121" editor="false" codeType="AAA121" label="业务类型" 
  	size="40" required="true" invalidText="业务类型不能为空"/>
  	<odin:select property="aae100" editor="false" value="1" codeType="AAE100" label="有效标记" 
  	size="40" required="true" invalidText="有效标记不能为空"/>
  	</tr>
  	<tr>
  	<odin:textEdit property="eaz056" colspan="4" label="支票用途" size="105" required="true" invalidText="支票用途不能为空"  />
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad20list"  title="支票用途信息" width="800"
			height="500" applyTo="div_grid1"  rowDbClick="doRowDClick"  >
			<odin:gridJsonDataModel id="ead133" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead133" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="eaz056" />
				<odin:gridDataCol name="aae100" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="ead133" header="支票用途ID" hidden="true" width="70" dataIndex="ead133" align="center" />
				<odin:gridColumn  header="业务类型" 
				width="45" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false" />
				<odin:gridColumn  header="支票用途"  width="180" dataIndex="eaz056"  />
				<odin:gridColumn  header="有效标志" align="center"
					width="60" dataIndex="aae100" codeType="AAE100" editor="select" edited="false" isLast="true"/>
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

