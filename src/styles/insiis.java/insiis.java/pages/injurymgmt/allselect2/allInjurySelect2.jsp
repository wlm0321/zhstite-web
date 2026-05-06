<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>工伤保险大额费用审批表</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="AllInjurySelect2.js"></script>
<script type="text/javascript" src="doCountStub.js"></script>
<script type="text/javascript" src="selectChangeStub.js"></script>
<script type="text/javascript" src="selectAAE002Stub.js"></script>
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

<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/allselect2/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/><!--人员ID  -->
<odin:hidden property="billtype"/><!--拨付单类型 1表示正常，2表示大额  -->
 <div id="div_grid1"></div>
 		<odin:gridSelectColJs name="elc054" codeType="ELC054" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ala040" codeType="ALA040"></odin:gridSelectColJs>
		<odin:grid property="ad11list" width="780" height="100" rowDbClick="doubleclick" title="工伤认定信息------请双击显示明细信息">	
			<odin:gridDataModel>
				
				<odin:gridDataCol name="ala040" /><!--伤残等级  -->
				<odin:gridDataCol name="elc054"  /><!--交通事故  -->
				<odin:gridDataCol name="alc020"  /><!--工伤发生时间  -->
				<odin:gridDataCol name="aaz127"/><!--工伤认定ID  -->
				<odin:gridDataCol name="aaz001"/><!-- 单位ID -->
				<odin:gridDataCol name="aab001"/><!-- 单位编码 -->
				<odin:gridDataCol name="aab004" isLast="true"/>	<!-- 单位名称 -->
			</odin:gridDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<!--<odin:gridColumn header="选择"   width="30" dataIndex="check"  renderer="checkChange"/>-->
				<odin:gridColumn header="工伤认定ID" width="65" required="true" dataIndex="aaz127"  />
				<odin:gridColumn header="工伤发生时间" width="35" align="center" dataIndex="alc020"/>
				<odin:gridColumn header="伤残等级 "   width="30" dataIndex="ala040" editor="select" codeType="ALA040"/>
				<odin:gridColumn header="交通事故" editor="select"  codeType="ELC054" width="50" dataIndex="elc054"  />
				<odin:gridColumn header="单位ID" width="65" required="true" dataIndex="aaz001"  hidden="true"/>
				<odin:gridColumn header="单位编码" width="65" required="true" dataIndex="aab001" />
				<odin:gridColumn header="单位名称" width="65" required="true" dataIndex="aab004" isLast="true"/>
			</odin:gridColumnModel>
			<odin:griddata>
			{data:[]}
			</odin:griddata>
		</odin:grid>
		
<div id="test2">
<odin:hidden property="aaz127"/>
  	<table>
  		<tr>
  			<odin:dateEdit property="aae002" label="业务年月" format="Ym"></odin:dateEdit>
  			<td width="10"></td>
  			<td><odin:button handler="selectLC" text="查询"></odin:button></td>
  			
  		</tr>
  		
  	</table> 
</div>	
<odin:groupBoxNew contentEl="test2" property="mygroupBox2" title="支付确认信息" collapsible="false"></odin:groupBoxNew>

	<tr>
	   <td>
		 <table id="eee" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		<odin:toolBar property="myToolBar">
		</odin:toolBar>
		<odin:gridSelectColJs name="ala041" codeType="ALA041"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false" property="grid1" topBarId="myToolBar"  width="784" height="250" title="工伤信息明细">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aaa121" /><!--业务类型 -->
				<odin:gridDataCol name="aae002" /><!-- 业务年月 -->
				<odin:gridDataCol name="aae002" /><!-- 业务日志ID -->
				<odin:gridDataCol name="ycxscbzj"/><!-- 一次性伤残补助金 -->
				<odin:gridDataCol name="szf"/><!-- 丧葬费 -->
				<odin:gridDataCol name="dsfzf"/><!-- 第三方支付 -->
				<odin:gridDataCol name="elc072"/><!-- 补差总额 -->
				<odin:gridDataCol name="ycxgwbzj"/><!-- 一次性工亡补助金lc04 ac73 -->
				<odin:gridDataCol name="elc014"/><!-- 一次性支付待遇lca2 -->
				<odin:gridDataCol name="eac050"/><!-- 一次性供养待遇ac80 -->
				<odin:gridDataCol name="elc007"/><!-- 实际报销金额 lc12-->
				<odin:gridDataCol name="elc004"/><!--医疗费用总额  -->
				<odin:gridDataCol name="elc005"/><!--目录外费用  -->
				<odin:gridDataCol name="alc178"/><!--辅助器具费用  -->
				<odin:gridDataCol name="ycxylbz"/><!-- 一次性医疗补助lcb2 -->
				<odin:gridDataCol name="elc075" /><!-- 鉴定费 -->
				<odin:gridDataCol name="aae013" isLast="true"  /><!-- 备注 -->
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridColumn  header="selectall" gridName="grid1"  width="20" dataIndex="check" editor="checkbox" edited="false" checkBoxClick="checkBoxClick"  checkBoxSelectAllClick="allcheckBoxClick" editor="checkbox" edited="true"/>
			<odin:gridColumn  header="工伤业务类型"  dataIndex="aaa121"  width="60"/>
			<odin:gridColumn  header="业务年月" dataIndex="aae002" width="60"></odin:gridColumn>
			<odin:gridColumn  hidden="true" header="业务日志ID" dataIndex="aaz002" width="60"></odin:gridColumn>
			<odin:gridColumn  header="一次性伤残补助金"  dataIndex="ycxscbzj"  width="80"/>
			<odin:gridColumn  header="丧葬费"  dataIndex="szf"  width="60"/>
			<odin:gridColumn  header=" 一次性工亡补助金"  dataIndex="ycxgwbzj"  width="80"/>
			<odin:gridColumn  header="一次性支付待遇"  dataIndex="elc014"  width="80"/>
			<odin:gridColumn  header="一次性供养待遇"  dataIndex="eac050"  width="80"/>
			
		  	<odin:gridColumn  header="鉴定费" dataIndex="elc075" width="60"></odin:gridColumn>
		  	<odin:gridColumn  header="医疗费用总额" dataIndex="elc004" width="60"></odin:gridColumn>
		  	<odin:gridColumn  header="目录外费用" dataIndex="elc005" width="60"></odin:gridColumn>
		  	<odin:gridColumn  header="实际报销金额" dataIndex="elc007" width="60"></odin:gridColumn>
			<odin:gridColumn  header="辅助器具费用" dataIndex="alc178" width="60"></odin:gridColumn>
			<odin:gridColumn  header=" 第三方支付" dataIndex="dsfzf" width="60"></odin:gridColumn>
			<odin:gridColumn  header="补差总额" dataIndex="elc072" width="60"></odin:gridColumn>
			<odin:gridColumn  header="一次性医疗补助" dataIndex="ycxylbz" width="80"></odin:gridColumn>
			<odin:gridColumn  header="备注" dataIndex="aae013" width="60" isLast="true"></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
      	  		data:[]
    		}				
			</odin:gridJsonData>
		</odin:editgrid>
</table>
</td>
</tr>
</odin:form>	
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
		setTimeout(Ext.getCmp('mygroupBox2').hide(),100);
		document.all.billtype.value = MDParam.param1;
		document.getElementById("grid1").style.display="none"; 
});
</script>
</body>
</html>
<tags:SysCalControl/>

