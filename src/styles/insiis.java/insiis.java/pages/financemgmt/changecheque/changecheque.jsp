<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>支票变更</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="changecheque.js"></script>
<script type="text/javascript" src="getChangeChequeStub.js"></script>
<style type="text/css">
.redbackgroundcolor {
	background-color: #C4FFFF;
}
.whitebackgroundcolor{
	background-color: #FFFFFF;
}
</style>
</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(s.getSysdate());
%>
<odin:base>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="保存"  handler="save" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/financemgmt/changecheque/SaveAction.do?method=save" method="post">
<div id="test1">
<table>
  	<tr>
  		<odin:textEdit property="eaz052_q" label="支票号码"/>
  		<odin:dateEdit property="eaz055_q" label="出票日期" format="Y-m-d" />
  		<odin:textEdit property="eaz053_q" label="收款人"/>
  	</tr>
  	<tr>
  		<td align="right" width="100" >
  		<td align="right" width="100" >
  		<td align="right" width="100" >
  		<td align="right" width="100" >
  		<td align="right" width="100" >
  		<td align="right" width="100" >
  		<td align="right" width="40" colspan="10"><odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<div id="test2">
<odin:hidden property="eaz050"/>
<odin:hidden property="eaz051"/>
<odin:hidden property="ead028"/>
<odin:hidden property="eaz110"/>
  	<table>
  		<tr>
  			<odin:select property="ead014" editor="false"  label="社保帐户" size="80" colspan="4" readonly="true" required="true" invalidText="社保帐户不能为空" disabled="true"/>
  		</tr>
  		<tr>
  			<odin:textEdit property="eaz052" label="支票号码" required="true" invalidText="支票号码不能为空" colspan="2" readonly="true"/>
  			<odin:textEdit property="eaz052_new" label="新支票号码" required="true" invalidText="新支票号码不能为空" colspan="2" />	
  		</tr>
  		<tr>
  			<odin:dateEdit property="eaz055" label="出票日期" value="<%=date%>" format="Y-m-d" required="true" invalidText="支付日期不能为空" colspan="2"/>
  			<odin:textEdit property="eaz053" label="收款人" required="true" invalidText="收款不能为空" colspan="2"/>
  		</tr>
  		<tr>
  			<odin:numberEdit property="eaz054" size="30" label="金额" readonly="true" colspan="2"/>
  			<odin:textEdit property="eaz056" size="30" label="用途" readonly="true" colspan="2"/>
  		</tr>
  		<tr>
  			<odin:textEdit property="eaz052_old"  size="30" label="原支票号码" colspan="2" readonly="true" />
  			<odin:select property="eaz057" size="30" codeType="EAZ057" editor="false" label="支票状态" readonly="true" colspan="2" disabled="true"/>
  		</tr>
  		<tr>
  			<odin:textEdit property="aae010" size="30" label="经办人" readonly="true" colspan="2"/>
  			<odin:dateEdit property="aae036" size="30" label="经办日期" format="Y-m-d"  colspan="2"/>
  		</tr>
  	</table> 
</div>	
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="支票信息" collapsible="true"></odin:groupBoxNew>
</odin:form>
 <div id="div_grid1"></div> 
 		<odin:gridSelectColJs name="ead014" codeType="EAD014" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="eaz057" codeType="EAZ057" ></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad19list"  title="支票信息数据" width="784"
			height="280" applyTo="div_grid1"  rowDbClick="doclick">
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="eaz050" />
				<odin:gridDataCol name="eaz051" />
				<odin:gridDataCol name="eaz052"  />
				<odin:gridDataCol name="eaz052_old"/>
				<odin:gridDataCol name="eaz053"/>
				<odin:gridDataCol name="eaz054" type="float" />
				<odin:gridDataCol name="eaz055"    />
				<odin:gridDataCol name="eaz056" />
				<odin:gridDataCol name="ead014" />
				<odin:gridDataCol name="eaz057" />
				<odin:gridDataCol name="eaz110" />
				<odin:gridDataCol name="ead028" />
				<odin:gridDataCol name="aae010" />
				<odin:gridDataCol name="aae036" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="支票ID" align="center"
					width="30" dataIndex="eaz050" hidden="true" />
				<odin:gridColumn header="社保帐户" width="150" required="true" editor="select" 
					edited="false" codeType="EAD014" dataIndex="ead014"  />
				<odin:gridColumn header="原支票ID" width="35" required="true"
					dataIndex="eaz110" hidden="true" />
				<odin:gridColumn header="支票类型" width="35" required="true"
					dataIndex="eaz051" hidden="true" />
				<odin:gridColumn header="支票号码" 
					width="50" align="center" dataIndex="eaz052"  />
				<odin:gridColumn header="原支票号码" 
					width="50" dataIndex="eaz052_old"  />
				<odin:gridColumn header="收款人" width="55" align="center"
					dataIndex="eaz053" />
				<odin:gridColumn header="金额" width="55" required="true"
					dataIndex="eaz054"  />
				<odin:gridColumn header="出票日期" width="65" required="true"
					dataIndex="eaz055"  />
				<odin:gridColumn header="用途" width="65" required="true"
					dataIndex="eaz056" />
				<odin:gridColumn header="支票状态" width="45" dataIndex="eaz057"
					editor="select" edited="false" codeType="EAZ057"/>
				<odin:gridColumn header="财务实收实付ID" width="50"  dataIndex="ead028" hidden="true" />
				<odin:gridColumn header="经办人" width="50" dataIndex="aae010"
					 hidden="true"  />
				<odin:gridColumn header="经办时间" width="50" dataIndex="aae036"
					 hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>	
</odin:base>
</body>
<script type="text/javascript">

Ext.onReady(function(){			
	setTimeout(Ext.getCmp('mygroupBox2').hide(),100);
	
});
</script>
</html>
<tags:SysCalControl/>

