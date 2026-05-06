<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>业务类型社保帐户关系</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="businesaccount.js"></script>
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
	<odin:buttonForToolBar  text="查询"  handler="getQuery" />
	<odin:buttonForToolBar  text="保存"  handler="getSave" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/businesaccount/SaveAndUpdateAction.do?method=saveAndUpdate" method="post">
<odin:groupBox title="业务类型社保帐户关系参数维护"> 
  <odin:hidden property="ead016"/>
  <table>
  	<tr>
  		<odin:select property="ead014" editor="false" size="80" codeType="EAD014" label="社保帐户"  required="true"  invalidText="社保帐户不能为空" colspan="4"/>
  	</tr>
  	<tr>
  	<odin:select property="aaa121" editor="false"  label="业务类型" codeType="AAA121"  required="true" invalidText="业务类型不能为空" colspan="2"/>
  	<odin:numberEdit property="ead017" required="true" decimalPrecision="0" validator="max" label="显示排序号" colspan="2"/>
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead014" codeType="EAD014" ></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad04list"  title="业务类型社保帐户关系信息" width="800"
			height="500" applyTo="div_grid1"  rowDbClick="doRowDClick"   >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead016"  />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="ead014" />
				<odin:gridDataCol name="ead017"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="业务类型社保帐户关系ID" align="center"
					width="40" dataIndex="ead016" hidden="true"/>
				<odin:gridColumn header="业务类型"  width="40" dataIndex="aaa121"  
				codeType="AAA121" editor="select" edited="false"  />
				<odin:gridColumn header="社保帐户名称"  width="40" dataIndex="aae009"  />
				<odin:gridColumn header="社保帐户ID"  width="40" dataIndex="ead014"  
				codeType="EAD014" editor="select" edited="false" hidden="true" />
				<odin:gridColumn header="显示排序号"  width="40" dataIndex="ead017" align="center" 
				 isLast="true"/>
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

