<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>财务业务接口参数</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="financeinterfacemaintenance.js"></script>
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
	<odin:buttonForToolBar  text="保存"  handler="getSave" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financeinterfacemaintenance/SaveAndUpdateAction.do?method=saveAndUpdate" method="post">
<odin:groupBox title="财务业务接口参数维护"> 
  <odin:hidden property="ead002"/>
  <table>
  	<tr>
  	<odin:select property="aaa121" editor="false" colspan="2" codeType="AAA121" label="业务类型" 
  	size="40" required="true" invalidText="业务类型不能为空"/>
  	<odin:select property="aae100" editor="false" colspan="2" codeType="AAE100" label="有效标志" 
  	size="40" required="true" value="1" invalidText="有效标志不能为空" />
  	</tr>
  	<tr>
  	<odin:textIconEdit property="ead003" iconClick="open" size="105"  readonly="false" label="传入参数定义" required="false"  colspan="4" />
  	</tr>
  	<tr>
  	<odin:textEdit property="ead004" size="105" required="false" colspan="4" label="参数描述" />
  	</tr>
  	<tr>
  	<odin:textEdit property="ead005" size="105" required="false" colspan="4" label="调用传入参数示例" />
  	</tr>
  	<tr>
  	<odin:textEdit property="ead006" size="105" required="false" colspan="4" label="传出参数定义" />
  	</tr>
  	<tr>
  	<odin:select property="ead019" size="105" editor="false"  codeType="EAD019"  required="false" colspan="4" label="调用过程名称" />
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead019" codeType="EAD019"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad01list"  title="财务业务接口参数" width="800"
			height="350" applyTo="div_grid1"  rowDbClick="doRowDClick"  >
			<odin:gridJsonDataModel id="ead002" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead002" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="ead003" />
				<odin:gridDataCol name="ead005" />
				<odin:gridDataCol name="ead006" />
				<odin:gridDataCol name="ead019" />
				<odin:gridDataCol name="aae100" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="财务业务接口参数ID" align="center"
					width="70" dataIndex="ead002" hidden="true"/>
				<odin:gridColumn header="业务类型"  width="40" dataIndex="aaa121"  
				codeType="AAA121" editor="select" edited="false" />
				<odin:gridColumn  header="传入参数定义" renderer="renderDigest"  width="100" dataIndex="ead003" />
				<odin:gridColumn  header="参数描述" renderer="renderDigest"  width="70" dataIndex="ead004" hidden="true"/>
				<odin:gridColumn  header="调用传入参数示例" renderer="renderDigest"  width="70" dataIndex="ead005" hidden="true"/>
				<odin:gridColumn  header="传出参数定义" renderer="renderDigest"  width="100" dataIndex="ead006" />
				<odin:gridColumn  header="调用过程名称"   width="100" dataIndex="ead019"  codeType="EAD019" editor="select" edited="false"/>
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

