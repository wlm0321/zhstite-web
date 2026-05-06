<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>凭证生成账套规则参数</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="certificatemappingaccount.js"></script>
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
	<odin:buttonForToolBar  text="保存" handler="save" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/certificatemappingaccount/SaveAction.do?method=save" method="post">
<odin:groupBox title="凭证生成账套规则参数信息定义维护"> 
	<odin:hidden property="ead171" />
  <table>
  	<tr>
  	<odin:select property="aaa121" editor="false" codeType="AAA121" label="业务类型" 
  	 required="true" invalidText="业务类型不能为空" colspan="4" size="80"/>
  	</tr>
  	<tr>
  	<odin:select property="ead014" editor="false"  codeType="EAD014" label="社保帐户ID" 
  	 required="true" invalidText="社保帐户不能为空" colspan="2" size="80"/>
  	 <odin:select property="ead172" editor="false"  codeType="EAD172" label="生成方式" 
  	 required="true" invalidText="生成方式不能为空" colspan="2"/>
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="ead014" codeType="EAD014" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead172" codeType="EAD172" ></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad21list"  title="凭证生成账套规则参数信息" width="800"
			height="500" applyTo="div_grid1"  rowDbClick="doRowDClick"  >
			<odin:gridJsonDataModel id="ead171" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead171" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="ead014" />
				<odin:gridDataCol name="ead172" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="ead171" header="凭证生成账套规则ID" hidden="true" width="70" dataIndex="ead133" align="center" />
				<odin:gridColumn  header="社保帐户"  width="70" dataIndex="ead014" codeType="EAD014" editor="select" edited="false"   />
				<odin:gridColumn  header="业务类型" 
				width="45" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false" />
				<odin:gridColumn  header="生成方式" 
					width="60" dataIndex="ead172" codeType="EAD172" editor="select" edited="false" isLast="true"/>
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

