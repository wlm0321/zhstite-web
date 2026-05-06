<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位应收核销</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="getPersonFundCollectInfoByManualInsertStub.js"></script>
<script type="text/javascript" src="Specialrepayable.js"></script>
<script type="text/javascript" src="OrgFundCancle.js"></script>
<script type="text/javascript" src="getEaz137Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
	<odin:keyMap property="testAddKey">
	    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>		
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared="" />
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="onSave" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
       	<odin:hidden property="aac001_p"/>
		<odin:hidden property="aaz001_p"/>
		<odin:hidden property="eac001"/>
		<odin:hidden property="aac003"/>
		<odin:hidden property="aae135"/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/specialrepayable/SaveAction.do?method=save" method="post">
       	<odin:hidden property="aac001"/>
       
		<odin:groupBox title="特殊补缴信息">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple  dispWidth="550" selectFailure="orgSearch" selectSuccess="getOrgInfo"/>
				</tr>
			</table>
			<table>
				<tr>
				   <odin:select property="aab033" codeType="AAB033" editor="false" label="征收方式" value="2" onchange="getEaa035"/> 
		           <odin:select property="eaa035" codeType="EAA035" label="缴费方式" value="1"/>
		           <odin:select property="eaz133" codeType="EAZ133" label="汇总结算方式"/>
		        </tr>
		    </table>	
		</odin:groupBox>
		<div id="div_grid1"></div>
		<odin:toolBar property="myToolBar">	
		  <odin:separator />
		  <odin:buttonForToolBar text="缴费明细增加" handler="openInsertWindow" split="true"></odin:buttonForToolBar>
		  <odin:separator/>
		  <odin:fill></odin:fill>  
		  <odin:separator />
		  <odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove" cls="x-btn-text-icon" tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
		  <odin:separator/>
		  <odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true" cls="x-btn-text-icon" tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>   
		</odin:toolBar> 
		 
		<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
		
		<odin:editgrid  property="grid1" topBarId="myToolBar"  title="人员应征明细" counting="true" autoFill="false"
				grouping="true" groupCol="year" width="790" sm="row" height="420" applyTo="div_grid1" forceNoScroll="false" >
			<odin:gridJsonDataModel>
				    <odin:gridDataCol name="check"/>
				    <odin:gridDataCol name="year"/>
				    <odin:gridDataCol name="flag"/>
				    <odin:gridDataCol name="aaz157"/>
				    <odin:gridDataCol name="aaz159"/>
				    <odin:gridDataCol name="aaz223"/>
				  	<odin:gridDataCol name="aae140"/>
				  	<odin:gridDataCol name="ezd001"/>
				  	<odin:gridDataCol name="aae002"/>
				  	<odin:gridDataCol name="aae003"/>
				  	<odin:gridDataCol name="aic020"/>
				  	<odin:gridDataCol name="eac003"/>
				  	<odin:gridDataCol name="aae058"/>
				  	<odin:gridDataCol name="allsum"/>
				  	<odin:gridDataCol name="aae020"/>
				  	<odin:gridDataCol name="aae022"/>
				  	<odin:gridDataCol name="aae021"/>
				  	<odin:gridDataCol name="aae023"/>
				  	<odin:gridDataCol name="aae024"/>
				  	<odin:gridDataCol name="aae025"/>
				  	<odin:gridDataCol name="aae026"/>
				  	<odin:gridDataCol name="aae027"/>
				  	<odin:gridDataCol name="aae028"/>
				  	<odin:gridDataCol name="aae029"/>
				  	<odin:gridDataCol name="aaa115"/>
				  	<odin:gridDataCol name="eac002"/>
				  	<odin:gridDataCol name="aab033"/>
				  	<odin:gridDataCol name="aaz289"/>
				  	<odin:gridDataCol name="ezd001"/>
				  	<odin:gridDataCol name="aae078"/>
				  	<odin:gridDataCol name="aae079" isLast="true"/>
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
			    	<odin:gridRowNumColumn />
			    	<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox"  width="30" edited="true"/>
			    	<odin:gridColumn  header="年度" dataIndex="year" width="30" hidden="true"/>
			    	<odin:gridColumn  header="修改标志" dataIndex="flag" edited="false" hidden="true"/>
			    	<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159" edited="false" hidden="true"/>
			    	<odin:gridColumn  header="人员参保明细ID" dataIndex="aaz157" edited="false" hidden="true"/>
			    	<odin:gridColumn  header="人员应征明细ID" dataIndex="aaz223" edited="false" hidden="true"/>
					<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="60"/>
				  	<odin:gridColumn  header="特殊标志" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="60"/>
				  	<odin:gridColumn  header="征收方式" dataIndex="aab033" width="60" codeType="AAB033" hidden="true" editor="select" edited="true"/>
					<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60" editor="text" edited="true"/>
					<odin:gridColumn  header="业务期" dataIndex="aae002" width="60" edited="false" editor="text" edited="true" hidden="true"/>
			        <odin:gridColumn  header="人员缴费基数" dataIndex="aic020" width="80" editor="number" edited="true"
			        			 countType="sum" renderer="odin.defaultSumRender"/>
			        <odin:gridColumn  header="缴费月数" dataIndex="eac003" width="80" editor="number" edited="true"
			        			 countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
			        <odin:gridColumn  header="应缴总金额" dataIndex="aae058" width="70" decimalPrecision="2" editor="number" edited="false"
			        			 countType="sum" renderer="odin.defaultSumRender"/>
			        <odin:gridColumn  header="个帐总金额" dataIndex="allsum" countType="sum" summaryRenderer="odin.defaultSumRender" width="70" hidden="true"/>
				  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" width="80" decimalPrecision="2" editor="number" edited="true"
				  				 countType="sum" renderer="odin.defaultSumRender"/>
				  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022"width="80" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender"/>
				  	<odin:gridColumn  header="单位应缴划账金额" dataIndex="aae021" width="110" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender"/>
				  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" width="110" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender"/>
				  	<odin:gridColumn  header="个帐应缴统筹金额" dataIndex="aae026" width="110" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
				  	<odin:gridColumn  header="个帐应缴统筹划账金额" dataIndex="aae027" width="130" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
				  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" width="130" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true" />
				  	<odin:gridColumn  header="财政应拨款划账金额" dataIndex="aae025" width="130" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
				  	<odin:gridColumn  header="其他来源二应缴金额" dataIndex="aae028" width="130" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
				  	<odin:gridColumn  header="其他来源二应缴划账金额" dataIndex="aae029" width="130" decimalPrecision="2" editor="number" edited="true"
				  	 			countType="sum" renderer="odin.defaultSumRender" hidden="true"/>
				  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="AAA115" editor="select" edited="true"/>
				  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="120" codeType="EAC002" editor="select" edited="true"/>
				  	<odin:gridColumn  header="征收规则参数类别" dataIndex="aaz289" width="120" codeType="AAZ289" editor="select" hidden="true" edited="true"/>
					<odin:gridColumn  header="特殊标志" dataIndex="ezd001" editor="select" codeType="EZD001" hidden="true" edited="true" width="50"/>
				  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="AAE078" edited="true"/>
				  	<odin:gridColumn  header="到账年月" dataIndex="aae079" width="80" editor="text" edited="true" isLast="true"/>
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
				 		data:[]	
					}
				</odin:gridJsonData>
			</odin:editgrid>
		<odin:window src="/pages/fundcollection/specialrepayable/OpenInsertWindow.jsp" title="缴费明细增加" id="insert" width="750" height="500"></odin:window>
<odin:hidden property="oldstr"/>
<odin:hidden property="aaz159_old"/>
<odin:hidden property="medstr"/>
<odin:hidden property="aaz159_med"/>
			<odin:hidden property="eaz137"/>

		</odin:form>
		<script>
			Ext.onReady(function(){
			var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
			
				odin.setSelectValue("eaz133","1");
			});
						
		</script>
</odin:base>
</body>
</html>


