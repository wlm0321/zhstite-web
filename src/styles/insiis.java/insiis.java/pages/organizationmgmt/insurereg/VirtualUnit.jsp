<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>虚拟单位参保登记</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="checkAab001IsExistOrNotStub.js"></script>
<script type="text/javascript" src="createAab001Stub.js"></script>
<script type="text/javascript" src="createAab002Stub.js"></script>
<script type="text/javascript" src="getEa33InfoStub.js"></script>
<script type="text/javascript" src="InsureReg.js"></script>
<script type="text/javascript" src="produceAab001Stub.js"></script>
<script type="text/javascript" src="produceAaz001Stub.js"></script>
</head>
<body>
<odin:base>
	<tags:ShortcutKey />
	<odin:form action="/com/insigma/siis/local/module/organizationmgmt/insurereg/SaveAction.do?method=save" method="post">
		<table>
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
		</table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
				iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"
				iconCls="iconToolBarBtnSave" isLast="true" />
		</odin:toolBar>
		<table width="100%" border="0" cellpadding="0" cellspacing="1">
			<tr>
				<odin:textEdit property="aab001_" label="单位编码" maxlength="20"
								onchange="checkAab001()" width="180"/>
				<odin:textEdit property="aab004_" label="单位名称" required="true" width="180"
								invalidText="单位名称不能为空" maxlength="100" onchange="check()"/>
				<odin:select property="eab014" label="单位属性" codeType="eab014" required="true" 
						 		editor="false" width="175"/>
				<odin:hidden property="aab001Flag" />
				<odin:hidden property="aaz001" />
			</tr>
			<tr>
				<odin:select property="aab301" label="所属行政区" codeType="AAB301" required="true"
					onchange="getEab009" editor="false" width="180"/>
				<odin:select property="eab009" label="所属镇、街道" codeType="EAB009" 
				 	onchange="getEab030" editor="false" width="180"/>
				<odin:select property="eab030" label="所属村、社区" codeType="EAB030" editor="false" width="175" />
			</tr>
			<tr>
				<odin:textEdit property="aae004" label="专管员姓名" maxlength="50" width="180" required="true"/>
				<odin:textEdit property="eac101" label="专管员手机" width="180" onchange="isMobile(this)" />
				<td colspan="2" nowrap="nowrap">
				<table>
					<tr>
						<odin:textEdit property="aae005_" label="专管员固定电话"
							 value="0573" maxlength="4" width="45" onchange="checkCode(this)" />
						<td>-</td>
						<odin:textEdit property="aae005" maxlength="15" width="110" onchange="isPhoneNumber(this)"/>
					</tr>
				</table>
				</td>
			</tr>
			<tr>
				<odin:dateEdit property="aab050" label="参保日期" required="true" maxlength="10" 
								onchange="checkAab050(this)" width="180" format="Y-m"/>
				<odin:select property="eab026" label="单位当前状态" codeType="EAB026" value="0" required="true"
								editor="false" width="175"/>
				<odin:textEdit property="aae013" label="备注" maxlength="100" width="180" colspan="4" />
			</tr>
		</table>
		
		<div id="div_group">
		<table>
			<odin:select property="aab019" label="单位类型" value="00" required="true" codeType="AAB019" 
							editor="false" width="180"/>
			<odin:textEdit property="aab002" label="社保登记证号" readonly="true" width="180"/>
		</table>
		</div>
		<odin:groupBoxNew contentEl="div_group" property="mygroupBox1" title="单位核心信息"  collapsible="true"></odin:groupBoxNew>
		
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab051" codeType="AAB051"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz132" codeType="EAZ132"></odin:gridSelectColJs>
		<odin:tab id="tab" width="100%" height="500">
			<odin:tabModel>
				<odin:tabItem title="险种信息" id="tab1"></odin:tabItem>
				<odin:tabItem title="银行帐号信息" id="tab2" isLast="true"></odin:tabItem>
			</odin:tabModel>
			<odin:tabCont itemIndex="tab1" className="tab1">
				<table>
					<tr>
						<td>
						<div id="gridDiv_grid1"></div>
						</td>
					</tr>
				</table>
			</odin:tabCont>
			<odin:tabCont itemIndex="tab2" className="">
				<table>
					<tr>
						<td>
						<div id="gridDiv_grid2"></div>
						</td>
					</tr>
				</table>
			</odin:tabCont>
		</odin:tab>

		<odin:editgrid property="ab02" width="782" height="500" sm="row" applyTo="gridDiv_grid1" autoFill="false" >
				<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aaz040" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="eaz132" />
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aab033" />
				<odin:gridDataCol name="aab050" />
				<odin:gridDataCol name="aae030" />
				<odin:gridDataCol name="aae041" />
				<odin:gridDataCol name="aab051" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="ezd001" />
				<odin:gridDataCol name="aae035" />
				<odin:gridDataCol name="aae160" />
				<odin:gridDataCol name="eaa018" />
				<odin:gridDataCol name="eaz138" />
				<odin:gridDataCol name="eac086" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="ab02" width="25" dataIndex="check" editor="checkbox" edited="true" checkBoxClick="checkInsure"/>
				<odin:gridColumn header="参保情况ID" width="50" dataIndex="aaz040" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="统筹区编码" width="50" dataIndex="aaa027" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="类型" width="20" dataIndex="eaz132" editor="select" codeType="EAZ132" edited="false" hidden="true"/>
				<odin:gridColumn header="事件ID" width="30" dataIndex="aaz308" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="组织ID" width="30" dataIndex="aaz001" editor="text" edited="false" hidden="true"/>
	            <odin:gridColumn header="险种类型" width="80" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>
	            <odin:gridColumn header="征收方式" width="80" dataIndex="aab033" codeType="AAB033" editor="select" edited="false"/>
	            <odin:gridColumn header="参保日期" width="100" dataIndex="aab050" editor="data" edited="false" hidden="true"/>
	            <odin:gridColumn header="开始年月" width="100" dataIndex="aae030" editor="data" edited="false" />
	            <odin:gridColumn header="参保状态" width="100" dataIndex="aab051" codeType="AAB051" editor="select" edited="false" />
	            <odin:gridColumn header="征缴参数规则类别" width="200" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
				<odin:gridColumn header="特殊标志" width="80" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
	            <odin:gridColumn header="变更日期" width="100" dataIndex="aae035" editor="date" edited="false" hidden="true" />
				<odin:gridColumn header="变更原因" width="100" dataIndex="aae160" editor="text" edited="false" hidden="true" />
	            <odin:gridColumn header="默认选中" width="80" dataIndex="eaa018" editor="checkbox" edited="false" hidden="true"/>
	            <odin:gridColumn header="绑定费率" dataIndex="eaz138" hidden="true"/>
	            <odin:gridColumn header="是否建账" width="80" dataIndex="eac086" editor="checkbox" edited="false" hidden="true" isLast="true"/>
          </odin:gridColumnModel>	
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>
		<odin:gridSelectColJs name="aaa082" codeType="AAA082"></odin:gridSelectColJs>
		<odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="单位银行帐户信息" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加" handler="doAdd"/>
			<odin:buttonForToolBar text="删除" handler="doCancel" isLast="true" />
		</odin:toolBar>
		<odin:editgrid property="ae52" width="783" height="400" sm="checkbox"
			applyTo="gridDiv_grid2" topBarId="btnToolBar" autoFill="false"
	             >
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="aaz311" />
			    <odin:gridDataCol name="aaz001" />
			    <odin:gridDataCol name="eaz132" />
				<odin:gridDataCol name="aaa082" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae010" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="银行账号ID" width="150" dataIndex="aaz311" 
				    editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="类型" width="50" dataIndex="eaz132" codeType="EAZ132"
					editor="select" edited="false"  hidden="true"/>
				<odin:gridColumn header="组织ID" width="50" dataIndex="aaz001"
					editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="帐号用途" width="150" dataIndex="aaa082" codeType="AAA082" 
				    editor="select" edited="true"/>
				<odin:gridColumn header="开户名" width="100" dataIndex="aae009"
					editor="text" edited="true" />
				<odin:gridColumn header="开户银行" width="250" dataIndex="aae008"
					editor="text" edited="true" />
				<odin:gridColumn header="银行帐号" width="200" dataIndex="aae010"
					editor="text" edited="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
			        data:[]
			    }
			</odin:gridJsonData>
		</odin:editgrid>
		
<odin:hidden property="eab010" value="0"/>	
<odin:hidden property="aab020" value="900"/>
</odin:form>
<script>
	Ext.onReady(function(){
	Ext.getCmp('mygroupBox1').hide();
	//单位当前状态
	var f="aaa102 = '0'";
	odin.loadDataForSelectStore('eab026','EAB026',null,f,true);
	odin.setSelectValue("eab026",'0');
	insertAab050();
	
	var s=MDParam.param1;//获取模块参数1的值
	//单位属性
	var f1="aaa102 = '"+s+"'";
	odin.loadDataForSelectStore('eab014','EAB014',null,f1,true);
	odin.setSelectValue("eab014",s);
	//单位类型
	var f2="aaa102 = '00'";
	odin.loadDataForSelectStore('aab019','AAB019',null,f2,true);
	odin.setSelectValue("aab019",'00');
	
	clearEab009();
   	clearEab030();
    getEa33Info(s,'00','1','',getAae140Success,null);
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

