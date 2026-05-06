<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<title>业务手工到账</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="AccountPayment.js"></script>
<script type="text/javascript" src="getTaxAccountDataStub.js"></script>
<script type="text/javascript" src="chechEae051Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>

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
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  isLast="true" text="到账"  handler="start"/>
</odin:toolBar>
<div id="test1">
<table>
  	<tr>
  		<odin:hidden property="aac003"/>
  		<odin:hidden property="aac001"/>
  		<tags:BasicCorpInfoSimple selectFailure="orgSearch" dispWidth="300"/>
    </tr>
    <tr>
    	<odin:select property="ead136" label="到账标志" codeType="EAD136" value="0"/>
  		<odin:select property="aab033" label="征收方式" codeType="AAB033" />
  		<odin:select property="aae140" label="险种类型" />
    </tr>
  	<tr>
  		
  		<odin:dateEdit property="begin_time" label="经办开始时间" format="Ymd" colspan="2" size="20"/>
  		<odin:dateEdit property="end_time" label="经办结束时间" format="Ymd" colspan="2" size="20"/>
  		<td align="right" width="40" colspan="10"><odin:button text="查询" handler ="query" /></td>
  	</tr>
  </table>
</div>
<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
<odin:form action="/com/insigma/siis/local/module/fundcollection/accountpayment/SaveAction.do?method=save" method="post">
<div id="test2">
<odin:hidden property="aaa121"/>
  	<table>
  		<tr>
  			<td colspan="2">
  				<odin:dateEdit property="aae228" label="到账日期" value="<%=date%>" format="Y-m-d" required="true" invalidText="到账日期不能为空" />
  			</td>
  			<td colspan="2">
  				<odin:textEdit property="eae051" label="票据号" />
  			</td>
  			<!--<td colspan="2">
  				<odin:select property="ead040" label="到账方式" data="['002','税务征收到账'],['003','社保自主征收到账']" required="true" invalidText="到账方式不能为空" />
  			</td>-->
  			<td align="right" width="20"></td>
			<td align="right" width="40"><odin:button text="确认到账" handler ="save" /></td>
  			<td align="right" width="20"></td>
  			<td align="right" width="40"><odin:button text="取消到账" handler ="cannel" /></td>
  		</tr>
  	</table> 
</div>
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="征收确认信息" collapsible="true"></odin:groupBoxNew>
<div id="div_grid1"></div>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:buttonForToolBar text="全选" iconCls="remove"    cls="x-btn-text-icon"  tooltip="全部添加" handler="doAddAll"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="全清" iconCls="remove"    cls="x-btn-text-icon" isLast="true" tooltip="全部清除" handler="doRemoveAll"></odin:buttonForToolBar>
</odin:toolBar>   
 		<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead136" codeType="EAD136"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae017" codeType="AAE017"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false" topBarId="myToolBar"
			property="ad10list"  title="财务应征数据" width="782"
			height="280" applyTo="div_grid1"  rowDbClick="showDetails"  >
			<odin:gridJsonDataModel id="id" root="data" 
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="aae002"/>
				<odin:gridDataCol name="aaz001"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aab004"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aaa121"/>
				<odin:gridDataCol name="aab033"/>
				<odin:gridDataCol name="aae020"/>
				<odin:gridDataCol name="aae022"/>
				<odin:gridDataCol name="aae024"/>
				<odin:gridDataCol name="aae026"/>
				<odin:gridDataCol name="aae028"/>
				<odin:gridDataCol name="ead168"/>
				<odin:gridDataCol name="ead169"/>
				<odin:gridDataCol name="total" />
				<odin:gridDataCol name="eae054" type='float'/>
				<odin:gridDataCol name="eae055" type='float'/>
				<odin:gridDataCol name="ead136"/>
				<odin:gridDataCol name="aae017"/>
				<odin:gridDataCol name="aae011"/>
				<odin:gridDataCol name="eae051"/>
				<odin:gridDataCol name="aae036" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" renderer="checkChange" width="30" dataIndex="check"  editor="checkbox" edited="false" />
				<odin:gridColumn id="yes" header="财务应征应付ID" align="center"
					width="30" dataIndex="ead001" hidden="true" />
				<odin:gridColumn header="费款所属期" width="55" align="center"
					dataIndex="aae002" />
				<odin:gridColumn header="组织ID" width="35" required="true"
					dataIndex="aaz001" hidden="true" />
				<odin:gridColumn header="人员ID" width="35" required="true"
					dataIndex="aac001"  hidden="true"/>
				<odin:gridColumn header="单位名称" width="65" required="true"
					dataIndex="aab004" renderer="renderDigest"/>
				<odin:gridColumn header="人员姓名" width="45" required="true"
					dataIndex="aac003"  renderer="renderDigest"/>
				<odin:gridColumn header="险种类型" editor="select" edited="false"
					codeType="AAE140" width="50" dataIndex="aae140"  />
				<odin:gridColumn header="业务类型" editor="select" edited="false"
					codeType="AAA121" width="50" dataIndex="aaa121"  />
				<odin:gridColumn header="征收方式" editor="select" edited="false"
					codeType="AAB033" width="50" dataIndex="aab033"  />
				<odin:gridColumn header="单位应缴总额" 
					width="50" align="center" dataIndex="aae020"  />
				<odin:gridColumn header="个人应缴总额" 
					width="50" align="center" dataIndex="aae022"  />
				<odin:gridColumn header="财政拨款总额" 
					width="50" align="center" dataIndex="aae024" hidden="true" />
				<odin:gridColumn header="其他来源一应征总额" 
					width="50" align="center" dataIndex="aae026" hidden="true" />
				<odin:gridColumn header="其他来源二应征总额" 
					width="50" align="center" dataIndex="aae028" hidden="true" />
				<odin:gridColumn header="社保应征总额" 
					width="50" align="center" dataIndex="ead168" hidden="true" />
				<odin:gridColumn header="地税应征总额" 
					width="50" align="center" dataIndex="ead169" hidden="true" />
				<odin:gridEditColumn header="收到单位金额" editor='number'width="50" hidden="true" align="center" dataIndex="eae054"/>
				<odin:gridEditColumn header="收到个人金额" editor='number'width="50" hidden="true" align="center" dataIndex="eae055"/>
				<odin:gridColumn header="总额" 
					width="50" align="center" dataIndex="total"  />
				<odin:gridColumn header="到账状态" editor="select" edited="false"
					codeType="EAD136" width="50" dataIndex="ead136" hidden="false" />
				<odin:gridColumn header="核销标志" editor="select" edited="false"
					codeType="AAE017" width="50" dataIndex="aae017" hidden="true" />
				<odin:gridColumn header="票据号" hidden="true" width="50" dataIndex="eae051"/>
				<odin:gridColumn header="经办人" width="50" dataIndex="aae011"/>
				<odin:gridColumn header="经办时间" width="50" dataIndex="aae036" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>	
<div id="test3">
<table>
	<tr>
		<odin:numberEdit property="times" colspan="2" decimalPrecision="0" label="选中:" value="0" readonly="true" size="25" />
		<td width="100"></td>
		<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="汇总金额:" value="0.00" readonly="true" size="25" />
	</tr>
</table>
</div>	
</odin:form>
</odin:base>
<script type="text/javascript">
// getDataDictionary(MDParam.param1,getDataDictionarySuccess,null);
// getCommunityBulwarkAccount(MDParam.param2,getCommunityBulwarkAccountSuccess,null);
Ext.onReady(function(){		
	var filter="aaa105 in ('1','3','4','5','2')";
	odin.loadDataForSelectStore('aae140','AAE140',null,filter);
	odin.setSelectValue('aae140', '10');
	odin.ext.getCmp('mygroupBox2').hide();
});
</script>
</body>
</html>
<tags:SysCalControl/>

