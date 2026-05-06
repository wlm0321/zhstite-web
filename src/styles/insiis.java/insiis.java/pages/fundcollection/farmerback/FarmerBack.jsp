<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农婚知青补缴退费</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FarmerBack.js"></script>
<script type="text/javascript" src="getAb10InfoStub.js"></script>
<script type="text/javascript" src="getAc43InfoStub.js"></script>
<script type="text/javascript" src="checkStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/fundcollection/farmerback/SaveAction.do?method=save" method="post">
	<br><table><tr><td height="8"></td></tr></table>
	<tags:BasicEmpInfo onPersonSelected="getPerInfo" onPersonCleared=""/>
	<tags:ShortcutKey/>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="" />
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
		<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar text="计算(<U>J</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
		<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	</odin:toolBar>

			<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
				<tr>
					<odin:numberEdit property="month" label="知青下乡年限(月)" decimalPrecision="0"></odin:numberEdit>
					<odin:textEdit property="eaz040" label="退还原因" size="80" required="true" colspan="4"></odin:textEdit>
				</tr>
				
				<tr>
					<odin:numberEdit property="ybjje1" label="已补缴养老金额" decimalPrecision="2" readonly="true"/>
					<odin:numberEdit property="ytje1" label="已补缴医保年限金额" decimalPrecision="2" readonly="true"/>
				</tr>
				<tr>
					<odin:numberEdit property="ybjje2" label="应退养老金额" decimalPrecision="2" readonly="true"/>
					<odin:numberEdit property="ytje2" label="应退医保年限金额" decimalPrecision="2"readonly="true"/>
				</tr>
				
				<tr>
					<odin:select property="aab033" label="征收方式" codeType="AAB033" value="3" editor="fasle" required="true"/>
					<odin:select property="eaa035" label="缴费方式" codeType="EAA035" value="2" editor="fasle" />
					<odin:select property="eaz133" label="汇总方式" codeType="EAZ133" value="2" editor="fasle" required="true"/>
				</tr>
				<!-- <tr>
				 <odin:select property="aae008"  label="开户银行"   codeType="AAE008"/>
				 <odin:textEdit property="aae009"  label="开户名"   />
                 <odin:textEdit property="aae010"  label="银行帐号"    />
			   </tr>	 -->
				<tr>
				   <odin:textEdit property="aae009"  label="开户名"   />
				   <odin:textEdit property="aae136"  label="身份证"   />
				</tr>
				<tr>
			     <odin:select property="aae008"  label="开户银行"   codeType="AAE008"/>
                 <odin:textEdit property="aae010"  label="银行帐号"    />
			   </tr>	
			   <odin:hidden property="aac001"/>
			</table>
			</odin:groupBox>
	
	<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae300" codeType="AAE300" ></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
	
	<div id="div_grid1"></div>
	<odin:toolBar  property="gridToolBar">
  	 <odin:fill></odin:fill>
  	 <odin:separator/>
  	<odin:buttonForToolBar text="过滤未选中的险种" iconCls="remove"    cls="x-btn-text-icon"  tooltip="过滤未选中的险种" handler="doRemoveAll"></odin:buttonForToolBar>
	<odin:separator/>
	<odin:buttonForToolBar text="取消过滤" iconCls="add" isLast="true"   cls="x-btn-text-icon"  tooltip="取消过滤" handler="doAddAll"></odin:buttonForToolBar>
	</odin:toolBar>  
	<odin:editgrid property="ab10" width="780" filterFunc="doFilterCheck" autoFill="true" forceNoScroll="true" counting="true"
					applyTo="div_grid1" topBarId="gridToolBar" grouping="true" sm="true" groupCol="year" height="160" title="缴费明细" rowDbClick="getAc43Information">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>
		<odin:gridDataCol name="year"/>
 		<odin:gridDataCol name="aaz223"/>
 		<odin:gridDataCol name="eaz058"/>
 		<odin:gridDataCol name="eaz035"/>
 		<odin:gridDataCol name="aaa027"/>
 		<odin:gridDataCol name="aab001"/>
 		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae002"/>
		<odin:gridDataCol name="aae003"/>
		<odin:gridDataCol name="aaa115"/>
		<odin:gridDataCol name="aab033"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aaz001"/>
		<odin:gridDataCol name="aae140"/>
		<odin:gridDataCol name="eac002"/>
		<odin:gridDataCol name="eac003"/>
		<odin:gridDataCol name="aic020"/>
		<odin:gridDataCol name="aae020"/>
		<odin:gridDataCol name="aae021"/>
		<odin:gridDataCol name="aae022"/>
		<odin:gridDataCol name="aae023"/>
		<odin:gridDataCol name="aae024"/>
		<odin:gridDataCol name="aae025"/>
		<odin:gridDataCol name="aae026"/>
		<odin:gridDataCol name="aae027"/>
		<odin:gridDataCol name="aae028"/>
		<odin:gridDataCol name="aae029"/>
		<odin:gridDataCol name="aae058"/>
		<odin:gridDataCol name="eac066"/>
		<odin:gridDataCol name="aac013"/>
		<odin:gridDataCol name="aaz157"/>
		<odin:gridDataCol name="aaz159"/>
		<odin:gridDataCol name="aaz289"/>
		<odin:gridDataCol name="aae017"/>
		<odin:gridDataCol name="ezd001"/>
		<odin:gridDataCol name="aae300"/>
		<odin:gridDataCol name="aaz308"/>
		<odin:gridDataCol name="aae078"/>
		<odin:gridDataCol name="aab001"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
        <odin:gridRowNumColumn />
		<odin:gridColumn header="selectall" gridName="ab10" width="25" dataIndex="check" editor="checkbox" edited="true"/>
		<odin:gridColumn header="年度"  width="30" dataIndex="year" editor="text" edited="true" hidden="true"/>
 		<odin:gridColumn header="人员应征明细ID" width="80" dataIndex="aaz223" hidden="true" edited="false"/>
 		<odin:gridColumn header="缴费结算单ID" width="80" dataIndex="eaz058" hidden="true" edited="false"/>
 		<odin:gridColumn header="结算号凭证号" width="80" dataIndex="eaz035" hidden="true" edited="false"/>
 		<odin:gridColumn header="统筹区编码" width="100" dataIndex="aaa027" hidden="true" edited="false"/>
 		<odin:gridColumn header="单位编码" width="100" dataIndex="aab001" edited="false" hidden="true"/>
 		<odin:gridColumn header="单位名称" width="100" dataIndex="aab004" edited="false" hidden="true"/>
		<odin:gridColumn header="业务期" width="70" dataIndex="aae002" edited="false"/>
		<odin:gridColumn header="应缴年月" width="70" dataIndex="aae003" edited="false" hidden="true"/>
		
		<odin:gridColumn header="单位编码" width="80" dataIndex="aab001" edited="false"/>
		<odin:gridColumn header="单位名称" width="120" dataIndex="aab004" edited="false"/>
		
		<odin:gridColumn header="应缴类型" width="50" dataIndex="aaa115" codeType="AAA115" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="征收方式" width="50" dataIndex="aab033" codeType="AAB033" hidden="true" editor="select" edited="false"/>
 		<odin:gridColumn header="人员ID" width="80" dataIndex="aac001" hidden="true" hidden="true" edited="false"/>
 		<odin:gridColumn header="组织ID" width="80" dataIndex="aaz001" hidden="true" hidden="true" edited="false"/>
		<odin:gridColumn header="险种类型" width="80" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>
		<odin:gridColumn header="人员应征明细类型" width="50" dataIndex="eac002" codeType="EAC002" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="缴费月数" width="50" dataIndex="eac003" hidden="true" edited="false"/>
		<odin:gridColumn header="人员缴费基数" width="100" dataIndex="aic020" hidden="true" edited="false"/>
		<odin:gridColumn header="总金额" width="60" dataIndex="aae058" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="单位应缴金额" width="80" dataIndex="aae020" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="单位应缴划账金额" width="100" dataIndex="aae021" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="个人应缴金额" width="80" dataIndex="aae022" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="个人应缴划账金额" width="110" dataIndex="aae023" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="财政应拨款金额" width="80" dataIndex="aae024" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="财政应拨款划账户金额" width="120" dataIndex="aae025" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="个帐应缴统筹金额" width="80" dataIndex="aae026" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
	    <odin:gridColumn header="个帐应缴统筹划账户金额" width="80" dataIndex="aae027" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
	    <odin:gridColumn header="其他来源二应缴金额" width="80" dataIndex="aae028" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="其他来源二应缴划账户金额" width="80" dataIndex="aae029" hidden="true" edited="false" countType="sum" renderer="odin.defaultSumRender"/>
		<odin:gridColumn header="参保身份" width="50" dataIndex="eac066" codeType="EAC066" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="用工形式" width="50" dataIndex="aac013" codeType="AAC013" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="人员保险明细ID" width="50" dataIndex="aaz157" hidden="true" edited="false"/>
		<odin:gridColumn header="人员参保关系ID" width="50" dataIndex="aaz159" hidden="true" edited="false"/>
		<odin:gridColumn header="征缴规则参数类别" width="50" dataIndex="aaz289" codeType="AAZ289" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="核销标志" width="50" dataIndex="aae017" codeType="AAE017" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="特殊标志" width="50" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false"/>
		<odin:gridColumn header="一次性缴费标志" width="50" dataIndex="aae300" codeType="AAE300" hidden="true" editor="select" edited="false"/>
		<odin:gridColumn header="事件ID" width="50" dataIndex="aaz308" hidden="true" edited="false"/>
		<odin:gridColumn header="足额到账标志" width="80" dataIndex="aae078" codeType="AAE078" editor="select" edited="false"/>
        <odin:gridColumn header="足额到账年月" width="40" dataIndex="aae079"  hidden="true" edited="false" isLast="true"/>
    </odin:gridColumnModel>
	<odin:gridJsonData>
		{data:[]}
	</odin:gridJsonData>
</odin:editgrid>
<odin:editgrid property="ac39" width="780"  autoFill="true" forceNoScroll="true"  
			 height="100" title="医保移交"  >
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="aic002"/>
		<odin:gridDataCol name="aic010"/>
		<odin:gridDataCol name="aic003"/>
		<odin:gridDataCol name="aic011"/>
		<odin:gridDataCol name="aic004"/>
		<odin:gridDataCol name="aic012" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
        <odin:gridRowNumColumn />
		<odin:gridColumn header="至75周岁月数" width="80" dataIndex="aic002" edited="false"/>
		<odin:gridColumn header="补75周岁金额" width="100" dataIndex="aic010" edited="false"/>
		<odin:gridColumn header="补年限月数" width="80" dataIndex="aic003" edited="false" />
		<odin:gridColumn header="补年限金额" width="100" dataIndex="aic011" edited="false" />
		<odin:gridColumn header="中断月数" width="80" dataIndex="aic004" edited="false" />
		<odin:gridColumn header="补中断金额" width="100" dataIndex="aic012" edited="false" isLast="true"/>
    </odin:gridColumnModel>
	<odin:gridJsonData>
		{data:[]}
	</odin:gridJsonData>
</odin:editgrid>
</odin:form>
<script type="text/javascript">
Ext.onReady(function(){
<!--		var f="aaa102 in ('2','3')";-->
<!--		odin.loadDataForSelectStore('aab033',"AAB033",null,f,null);-->
<!--		var f1="aaa102 in ('10','11','20','21')";-->
<!--		odin.loadDataForSelectStore('aae140',"AAE140",null,f1,null);-->
});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

