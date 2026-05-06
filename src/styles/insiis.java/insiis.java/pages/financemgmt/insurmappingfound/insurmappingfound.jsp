<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>保险险种对应基金参数</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="insurmappingfound.js"></script>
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
<odin:form   action="/com/insigma/siis/local/module/financemgmt/insurmappingfound/SaveAndUpdateAction.do?method=saveAndUpdate" method="post">
<odin:groupBox title="保险险种对应基金参数维护"> 
  <odin:hidden property="aaz072"/>
  <table>
  	<tr>
  	<odin:select property="aae140" editor="false" codeType="AAE140" label="险种类型" 
  	size="40" required="true" invalidText="险种类型不能为空" onchange="changed()" />
  	<odin:select property="aaa007" editor="false" codeType="AAA007" label="基金类别" 
  	size="40" required="true" invalidText="基金类别不能为空" />
  	</tr>
  	<tr>
  	<odin:textEdit property="aaa027" label="统筹区编码" size="40" required="false" />
  	<odin:select property="aae100" value="1" editor="false" codeType="AAE100" label="有效标记" 
  	size="40" required="true" invalidText="有效标记不能为空" />
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aaa007" codeType="AAA007" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="aa15list"  title="保险险种对应基金参数" width="800"
			height="500" applyTo="div_grid1"  rowDbClick="doRowDClick"  >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaz072" />
				<odin:gridDataCol name="aaa007" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="aae100" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="保险险种对应基金参数ID" align="center"
					width="70" dataIndex="aaz072" hidden="true"/>
				<odin:gridColumn header="险种类型"  width="70" dataIndex="aae140"  
				codeType="AAE140" editor="select" edited="false" />
				<odin:gridColumn header="基金类别"  width="70" dataIndex="aaa007"  
				codeType="AAA007" editor="select" edited="false" />
				<odin:gridColumn  header="统筹区编码" align="center"
					width="70" dataIndex="aaa027" />
				<odin:gridColumn header="有效标记" codeType="AAE100" editor="select" edited="false" 
					width="55" align="center" dataIndex="aae100" isLast="true"/>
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

