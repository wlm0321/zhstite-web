<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>


<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位参保登记</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getAaa149valueStub.js"></script>
<script type="text/javascript" src="produceAab001Stub.js"></script>
<script type="text/javascript" src="chkproAab001Stub.js"></script>
<script type="text/javascript" src="checkAab001IsExistOrNotStub.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="checkTaxidStub.js"></script>
<script type="text/javascript" src="createAab001Stub.js"></script>
<script type="text/javascript" src="createAab002Stub.js"></script>
<script type="text/javascript" src="getAaa149ByAab022Stub.js"></script>
<script type="text/javascript" src="getAab030ByAab001Stub.js"></script>
<script type="text/javascript" src="getEa33InfoStub.js"></script>
<script type="text/javascript" src="getElb002Stub.js"></script>
<script type="text/javascript" src="InsureReg.js"></script>
<script type="text/javascript" src="getUnitsLandInfoStub.js"></script>
<script type="text/javascript" src="produceAaz001Stub.js"></script>
<script type="text/javascript" src="getJXYRBDTOStub.js"></script>
</head>
<body onload="OrgNameFocus()">
<odin:base>
	<tags:ShortcutKey />
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/insurereg/SaveAction.do?method=save"
		method="post">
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
			<odin:buttonForToolBar text="获取一日办数据(<U>S</U>)" handler="getJXYRBDTOStub"
				iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear"
				iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"
				handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
			cellspacing="1">
			<tr bgcolor="#ffffff">
				<odin:textEdit property="aab030" label="地税交互码" required="true" maxlength="20" 
					 onchange="checkAab030()" invalidText="地税交互码不能为空"  />
				<odin:textEdit property="aab004_" label="单位名称" required="true" maxlength="100"
					colspan="4" invalidText="单位名称不能为空" onchange="check()" width="430"/>
			</tr>
			<tr bgcolor="#ffffff">
				<odin:textEdit property="aab001_" label="单位编码" maxlength="14" required="true" onchange="checkAab001()" />
				<odin:textEdit property="aae006" label="单位地址" required="true" maxlength="100"
					colspan="4" width="430"/>
			</tr>
			<tr  bgcolor="#ffffff">
				<odin:textEdit property="aab002" label="社保登记证号" />
				<odin:select property="aab019" label="单位类型" codeType="AAB019" required="true"
					invalidText="单位类型不能为空" onchange="getAae140()" editor="false" value="10" />
				<odin:select property="aab020" label="经济类型" codeType="AAB020"	required="true"
					invalidText="经济类型不能为空" editor="false" value="150" />
			</tr>
			<tr bgcolor="#ffffff">
				<odin:select property="aab301" label="所属行政区" codeType="AAB301" required="true"
					onchange="getEab009" editor="false" filter=" aaa102 in ('330411','330402') "/>
				<odin:select property="eab009" label="所属镇、街道" codeType="EAB009" required="true"
				 	onchange="getEab030" editor="false"/>
				<odin:select property="eab030" label="所属村、社区" codeType="EAB030" editor="false" />
			</tr>
			<tr bgcolor="#ffffff">
			<td colspan="2">
			<table border="0">
			<tr>	
				<td>
					<odin:textEdit property="aab003_" label="组织机构代码" 
									maxlength="8"  required="false" onchange="checkorg(this)" width="80" />	
				</td>
				<td>-</td>
					<td>
					<odin:textEdit property="aab003" maxlength="1"  required="false" onchange="Validate(this)" width="20" />
					</td>
				</tr>
				</table>
			</td>
			
				<odin:select property="eab025" label="所属行业(大)" codeType="EAB025" required="true"
				onchange="getAab022" editor="false" />
			    <odin:select property="aab022" label="所属行业(小)" codeType="AAB022" required="true" onchange="getAae140"/>
			</tr>
			<tr bgcolor="#ffffff">
				<odin:select property="aab021" label="隶属关系" codeType="AAB021" editor="false" value="40" />
					<odin:select property="aab023" label="主管部门" codeType="AAB023" value="199"/>
				<odin:select property="tcq001" label="预算内外" codeType="TCQ001" />
			</tr>
		</table>
		
		<!-- 建设工伤新加  -->
		
		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
			<tr></tr>
			<odin:tabLayOut />
			
			<tr>
				<odin:numberEdit property="aae019" label="项目合同金额(元)"  maxlength="16" decimalPrecision="2" ></odin:numberEdit>
				<odin:dateEdit property="elb001" label="开工日期" width="144" onchange="checkelb001(this)" />
				<odin:textEdit property="elb003" label="项目施工期限(天)"  onchange="ckeckelb003()"/>
			</tr>
			<tr>
				<odin:dateEdit property="elb002" label="竣工日期" width="144" />
				<odin:hidden property="aab001Flag" />
				<odin:hidden property="aaz001" />
			</tr>
			
		</table>
		<!--建设工伤新加  -->

		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0" cellspacing="1">
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px">法定代表人</font></div>
				</td>
				<td colspan="2" align="center" width="45%">
				<table>
					<tr>
						<odin:textEdit property="aae045" label="&nbsp;&nbsp;法人姓名" 
								maxlength="50" required="true" width="200" />
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae046" label="&nbsp;&nbsp;身份证号" width="235" 
							maxlength="18"/>
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" nowrap="nowrap" width="45%">
				<table>
					<tr>
						<odin:textEdit property="eac153_" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;法人固定电话" 
							 value="0573" maxlength="4" width="40" onchange="checkCode(this)"/>
						<td>-</td>
						<odin:textEdit property="eac153" maxlength="15" width="150" onchange="isPhoneNumber(this)"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				  <table>
					<tr>
						<odin:textEdit property="eac154" label="&nbsp;&nbsp;法人手机" maxlength="50" width="235" onchange="isMobile(this)"/>
					</tr>
				  </table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px">缴费单位专管员</font></div>
				</td>
				<td colspan="2" align="center" width="45%">
				<table>
					<tr>
						<odin:textEdit property="aae004" label="专管员姓名" maxlength="50" required="true" width="200" />
					</tr>
				</table>
				</td>	
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="eac155" label="&nbsp;&nbsp;所在部门" maxlength="50" width="235" />
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" nowrap="nowrap" width="45%">
				<table>
					<tr>
						<odin:textEdit property="aae005_" label="&nbsp;&nbsp;&nbsp;&nbsp;专管员固定电话"
							 value="0573" maxlength="4" width="45" onchange="checkCode(this)" />
						<td>-</td>
						<odin:textEdit property="aae005" maxlength="15" width="145" onchange="isPhoneNumber(this)"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="eac101" label="专管员手机" width="235" onchange="isMobile(this)" />
					</tr>
				</table>
				</td>
			</tr>
		</table>
		<div id="div1">
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0" cellspacing="1">
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px"></font>工商登记执照信息</div>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:select property="aab006" label="&nbsp;&nbsp;&nbsp;执照种类" value="1" codeType="AAB006" width="200" editor="false"/>
					</tr>
				</table>
				</td><td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aab007" label="&nbsp;&nbsp;执照号码" maxlength="20" width="235" onchange="checkAab007()"/>
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" align="center" width="45%">
				<table>
					<tr>
						<odin:dateEdit property="aab008" label="&nbsp;&nbsp;&nbsp;发照日期"
							 width="200" maxlength="10" onchange="checkAab008(this)" />
					</tr>
				</table>
				</td>
				<td colspan="2" nowrap="nowrap" align="center">
				<table>
					<tr>
						<odin:dateEdit property="eab034" label="执照有效期"
						               width="114" maxlength="10" onchange="checkEab034(this)"/>
						<td>-</td>
						<odin:dateEdit property="eab035" maxlength="10" width="114" onchange="checkEab035(this)"/>
					</tr>
				</table>
				</td>
			</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="div1" property="mygroupBox1" title="工商登记执照信息" collapsible="true"></odin:groupBoxNew>
		<div id="div2">
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0" cellspacing="1">
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px"></font>批准成立信息</div>
				</td>
				<td colspan="2" align="center" width="45%">
				<table>
					<tr>
						<odin:textEdit property="aae048" label="&nbsp;&nbsp;&nbsp;批准部门" width="200" />
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:dateEdit property="aae049" label="&nbsp;&nbsp;批准日期" width="235" maxlength="10" onchange="checkAae049(this)" />
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" align="center" width="45%">
				<table>
					<tr>
						<odin:textEdit property="aae051" label="&nbsp;&nbsp;&nbsp;批准文号" maxlength="50" width="200" />
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:dateEdit property="aae047" label="&nbsp;&nbsp;成立日期" maxlength="10" width="235" onchange="checkAae047(this)"/>
					</tr>
				</table>
				</td>
			</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="div2" property="mygroupBox2" title="批准成立信息" collapsible="true"></odin:groupBoxNew>
		<div id="div3">
			<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0" cellspacing="1">
				<tr bgcolor="#ffffff">
					<odin:dateEdit property="aab050" label="参保日期" required="true" maxlength="10" 
									onchange="checkAab050(this)" format="Y-m" />
					<odin:select property="eab031" label="双低标识" required="true" codeType="EAB031" 
									value="0" editor="false" onchange="getAae140()"/>
					<odin:textEdit property="eac150" label="传真" onchange="checkTax()"/>
				</tr>
				<tr bgcolor="#ffffff">
					<odin:select property="aaa149" label="行业风险类别" codeType="AAA149" editor="false" required="true"/>
					<odin:select property="aaa148" label="特殊企业类别" codeType="AAA148" editor="false" value="9"/>
					<odin:select property="eab014" label="单位属性" codeType="eab014"
					  value="0" required="true" editor="false" onchange="getAae140()"/>
				</tr>
		        <tr bgcolor="#ffffff">
				<odin:textEdit property="aae007" label="邮政编码" onchange="checkAae007()" maxlength="6" value="314000" />
					<odin:select property="eab026" label="单位当前状态" codeType="EAB026"
								value="0" required="true" editor="false"/>
				<odin:select property="eab029" label="单位规模" codeType="EAB029" editor="false"/>
				</tr>
		        <tr bgcolor="#ffffff">
					<odin:textEdit property="aae013" label="备注" colspan="6" width="685" maxlength="100"/>
				</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="div3" property="mygroupBox3" title="其他信息" collapsible="true"></odin:groupBoxNew>
	
		<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab051" codeType="AAB051"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd001" codeType="EZD001"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz132" codeType="EAZ132"></odin:gridSelectColJs>
		<odin:tab id="tab" width="100%" height="400">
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

		<odin:editgrid property="ab02" width="783" height="350" applyTo="gridDiv_grid1" autoFill="false" sm="row" >
				<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" type="boolean" />
				<odin:gridDataCol name="aaz040" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="eaz132" />
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aab033" />
				<odin:gridDataCol name="aab050" />
				<odin:gridDataCol name="aae030" />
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
	            <odin:gridColumn header="险种类型" width="100" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>
	            <odin:gridColumn header="征收方式" width="80" dataIndex="aab033" codeType="AAB033" editor="select" edited="false"/>
	            <odin:gridColumn header="参保日期" width="80" dataIndex="aab050" editor="data" edited="false" hidden="true"/>
	            <odin:gridColumn header="开始年月" width="100" dataIndex="aae030" editor="data" edited="false" />
	            <odin:gridColumn header="参保状态" width="80" dataIndex="aab051" codeType="AAB051" editor="select" edited="false" />
	            <odin:gridColumn header="征缴参数规则类别" width="200" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
				<odin:gridColumn header="特殊标志" width="80" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
	            <odin:gridColumn header="变更日期" width="80" dataIndex="aae035" editor="date" edited="false" hidden="true" />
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
		<odin:editgrid property="ae52" width="783" height="230" sm="checkbox"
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
				<odin:gridColumn header="开户名" width="150" dataIndex="aae009"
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
</odin:form>
<script>
	Ext.onReady(function(){	
	Ext.getCmp('mygroupBox1').collapse();
	Ext.getCmp('mygroupBox2').collapse();
	//	Ext.getCmp('mygroupBox3').collapse();
	//单位当前状态
	var f="aaa102 = '0'";
	odin.loadDataForSelectStore('eab026','EAB026',null,f,true);
	odin.setSelectValue("eab026",'0');
	var f1="aaa102 = '0'";
	odin.loadDataForSelectStore('eab014','EAB014',null,f1,true);
   	odin.setSelectValue("eab014",'0');
   	getAae140();
   	getEab009();
   	clearEab030();
   	//clearAab022();
   	getAab022();
   	//odin.setSelectValue("aab022",'0300');
	insertAab050();
	proAab001();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl />

