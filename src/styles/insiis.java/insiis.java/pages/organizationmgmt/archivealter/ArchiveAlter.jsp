<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位信息修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ArchiveAlter.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getOrgInfoStub.js"></script>
<script type="text/javascript" src="checkIdCardStub.js"></script>
<script type="text/javascript" src="checkTaxidStub.js"></script>
<script type="text/javascript" src="getOrgAccInfoStub.js"></script>
<script type="text/javascript" src="getAaa149ByAab022Stub.js"></script>
<script type="text/javascript" src="checkAab030IsPaternityOrNotStub.js"></script>
<script type="text/javascript" src="checkAab001IsExistOrNotStub.js"></script>
<script type="text/javascript" src="getAab030ByAab001Stub.js"></script>
<script type="text/javascript" src="checkAab001IsExistOrNotStub.js"></script>
<script type="text/javascript" src="getOneDayBeforeStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/archivequery/getAea001Stub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/archivealter/UpdateInfoAction.do?method=updateInfo"
		method="post">
		<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
	    <odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar text="社保登记证打印(<U>P</U>)" handler="inprint" iconCls="iconToolBarBtnSave"/>
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" 
				iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"
				iconCls="iconToolBarBtnSave" isLast="true" />
		</odin:toolBar>
		<odin:groupBox title="查询条件">
		<tr>
			<td >
				<table width="100%">
					<tr>
					<td>&nbsp;&nbsp;</td>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInf"
					dispWidth="515" selectFailure="orgSearch" label="单位查询" />
					</tr>
				</table>
				</td>
		</tr>
		</odin:groupBox>
		<div id="hexin">
        	<table width="100%" border="0" cellpadding="0" cellspacing="1">
				<tr>
					<odin:textEdit property="aab030"  label="税号" maxlength="15" 
									invalidText="税号不能为空" readonly="true" onchange="checkTaxId()" />
					<odin:textEdit property="aab004_" label="单位名称" colspan="4" width="420" maxlength="100"
						 			invalidText="单位名称不能为空" />
				</tr>
				<tr>
					<odin:textEdit property="aab001_" label="单位编码" maxlength="14" onchange="checkAab001()" />
					<odin:select property="aab019" label="单位类型" codeType="AAB019" maxlength="3" 
						 invalidText="单位类型不能为空" editor="false" onchange="changeJudge()"/>
					<odin:select property="eab014" label="&nbsp;&nbsp;&nbsp;&nbsp;单位属性" colspan="2" codeType="eab014" value="0" 
						 editor="false" onchange="changeJudge()"/>
				</tr>
				<tr>
					<odin:select property="aab020" label="经济类型" codeType="AAB020" maxlength="3"
						 invalidText="经济类型不能为空" editor="false"/>
					<odin:select property="eab031" label="双低标识" codeType="EAB031"
						 editor="false" onchange="changeJudge()"/>
				<!--	<odin:textEdit property="aab003" label="组织机构代码" maxlength="10"/>-->
				<td  colspan="2">
				<div align="left">
					<table>
						<tr>
							<td>
							<odin:textEdit property="aab003_" label="组织机构代码" 
									maxlength="8"   required="true" onchange="checkorg(this)" width="80"  />
									</td>
							<td>-</td>
							<td>
							<odin:textEdit property="aab003" maxlength="2" required="true" onchange="Validate(this)" width="20" />
							</td>
						<tr>
					</table>
				</div>
				<td>
				</tr>
				<tr>
					<odin:textEdit property="aab002" label="社保登记证号" />
					<odin:select property="eab026" label="单位当前状态" codeType="EAB026" value="0"
						 editor="false"/>
				</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="hexin" property="mygroupBox1" title="单位核心信息"  collapsible="true"></odin:groupBoxNew>
		<div id="jiben">
			<table width="100%" border="0" cellpadding="0" cellspacing="1">
				<tr>
					<td colspan="4" align="center" nowrap="nowrap">
					<table>
						<tr>
							<odin:dateEdit property="aab036" label="社保登记证有效期"
							                maxlength="10" onchange="checkAab036(this)"/>
							<td>-</td>
							<odin:dateEdit property="aab036_" maxlength="10" onchange="checkAab036_(this)"/>
						</tr>
					</table>
					</td>
				</tr>
				 <tr>
					<odin:textEdit property="aae007" label="邮政编码" onchange="checkAae007()" maxlength="6"/>
					<odin:textEdit property="aae006" label="单位地址" colspan="4" width="415" maxlength="100"/>
				</tr>
				<tr>
						<odin:textEdit property="aea001" colspan="8" label="单位通讯地址" width="650" ></odin:textEdit>
				</tr>
				<tr>
					<odin:select property="aab301" label="所属行政区" codeType="AAB301" editor="false" 
								 onchange="getEab009" required="true" filter=" aaa102 in ('330402','330411') "/>
					<odin:select property="eab009" label="所属镇、街道" codeType="EAB009" editor="false" 
								 onchange="getEab030" />
					<odin:select property="eab030" label="所属村、社区" codeType="EAB030" editor="false"/>
			 	</tr>
				<tr>
					<odin:select property="eab025" label="所属行业(大)" codeType="EAB025" maxlength="20" 
								 onchange="getAab022" editor="false"/>
					<odin:select property="aab022" label="所属行业(小)" codeType="AAB022" editor="false"/>
					<odin:select property="eab029" label="单位规模" codeType="EAB029" editor="false" />
				</tr>
				<tr>
					<odin:select property="aaa149" label="行业风险类别" codeType="AAA149" editor="false"/>
					<odin:select property="aaa148" label="特殊企业类别" codeType="AAA148" editor="false"/>
					<odin:select property="aab021" label="隶属关系" codeType="AAB021" editor="false"/>
				</tr>
				<tr>
					<odin:select property="tcq001" label="预算内外" codeType="TCQ001" editor="false" />
					<odin:select property="aab023" label="主管部门" codeType="AAB023" />
					<odin:textEdit property="eac150" label="传真" maxlength="50" onchange="checkTax()"/>
				</tr>
			</table>
		<!-- 建设工伤新加  -->
		<div id="test">
			<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
				<tr></tr>
				<odin:tabLayOut />
				<tr>
					<odin:numberEdit property="aae019" label="项目合同金额(元)"  maxlength="16" decimalPrecision="2" ></odin:numberEdit>
					<odin:dateEdit property="elb001" label="开工日期" onchange="checkelb001(this)"/>
				</tr>
				<tr>
					<odin:textEdit property="elb003" label="项目施工期限(天)" onchange="checkelb002(this)"/>
					<odin:dateEdit property="elb002" label="竣工日期" />
				</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="test" property="mygroupBox" title="建设工伤信息"  collapsible="true"></odin:groupBoxNew>
		<!--建设工伤新加  -->
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0"
			cellspacing="1">
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="9%">
				<div align="center"><font style="font-size: 12px">法定代表人</font></div>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae045" label="&nbsp;&nbsp;法人姓名" 
							maxlength="50" width="200"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae046" label="&nbsp;身份证号"
							 width="200" maxlength="18" />
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" nowrap="nowrap">
				<table>
					<tr>
						<odin:textEdit property="eac153_" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;法人固定电话" 
									maxlength="4" width="40" onchange="checkCode(this)" />
						<td>-</td>
						<odin:textEdit property="eac153" maxlength="15" width="150" onchange="isPhoneNumber(this)"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				  <table>
					<tr>
						<odin:textEdit property="eac154" label="&nbsp;&nbsp;法人手机" 
							maxlength="50" width="200" onchange="isMobile(this)"/>
					</tr>
				  </table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px">缴费单位专管员</font></div>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae004" label="专管员姓名" 
							maxlength="50" width="200"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="eac155" label="&nbsp;&nbsp;所在部门" 
							maxlength="50" width="200" />
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" nowrap="nowrap">
				<table>
					<tr>
						<odin:textEdit property="aae005_" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;专管员固定电话"
							maxlength="4" width="40" onchange="checkCode(this)" />
						<td>-</td>
						<odin:textEdit property="aae005" maxlength="15" width="150" onchange="isPhoneNumber(this)"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="eac101" label="专管员手机" width="200" onchange="isMobile(this)" />
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%" style="">
				<div align="center"><font style="font-size: 12px">工商登记执照信息</font></div>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:select property="aab006" label="&nbsp;&nbsp;&nbsp;执照种类"
							codeType="AAB006" width="200" editor="false"/>
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aab007" label="&nbsp;&nbsp;执照号码"
							maxlength="20" width="200" onchange="checkAab007()"/>
					</tr>
				</table>
				</td>
				</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:dateEdit property="aab008" label="&nbsp;&nbsp;&nbsp;发照日期"
							 width="200" maxlength="10" onchange="checkAab008(this)" />
					</tr>
				</table>
				</td>
				<td colspan="2" align="center" nowrap="nowrap">
				<table>
					<tr>
						<odin:dateEdit property="eab034" label="执照有效期"
						                width="95" maxlength="10" onchange="checkEab034(this)"/>
						<td>-</td>
						<odin:dateEdit property="eab035" maxlength="10" width="95" onchange="checkEab035(this)"/>
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px">批准成立信息</font></div>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae048" width="200"
						label="&nbsp;&nbsp;&nbsp;批准部门" />
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:dateEdit property="aae049" width="200" maxlength="10"
						label="&nbsp;&nbsp;批准日期" onchange="checkAae049(this)" />
					</tr>
				</table>
				</td>
			</tr>
			<tr bgcolor="#ffffff">
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae051" label="&nbsp;&nbsp;&nbsp;批准文号" 
							maxlength="50" width="200" />
					</tr>
				</table>
				</td>
				<td colspan="2" align="center">
				<table>
					<tr>
						<odin:dateEdit property="aae047" label="&nbsp;&nbsp;成立日期"
								width="200" maxlength="10" onchange="checkAae047(this)"/>
					</tr>
				</table>
				</td>
			</tr>
		</table>
		</div>
		<odin:groupBoxNew contentEl="jiben" property="mygroupBox2" title="单位基本信息" collapsible="true"></odin:groupBoxNew>
		
			<table width="100%" border="0" cellpadding="0" cellspacing="1">
					<odin:dateEdit property="aae035" label="变更年月" required="true" format="Y-m" readonly="true" />
					<odin:textEdit property="aae160" label="变更原因" colspan="4" width="450" required="true"/>
			</table>
		
        <div id="div_grid1"></div>
        <odin:gridSelectColJs name="eaz132" codeType="EAZ132"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa082" codeType="AAA082"></odin:gridSelectColJs>
		<odin:toolBar property="btnToolBar">
			<odin:textForToolBar text="单位银行帐户信息" />
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加" handler="doAdd" />
			<odin:buttonForToolBar text="删除" handler="doCancel" isLast="true" />
		</odin:toolBar>
		<odin:editgrid property="ae52" width="781" height="200" sm="checkbox"
			topBarId="btnToolBar" applyTo="div_grid1" autoFill="false">
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="eaz132" />
			    <odin:gridDataCol name="aaz001" />
			    <odin:gridDataCol name="aaz311" />
				<odin:gridDataCol name="aaa082" />
				<odin:gridDataCol name="aae009" />
				<odin:gridDataCol name="aae008" />
				<odin:gridDataCol name="aae010" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="类型" width="50" dataIndex="eaz132"
					 edited="false" editor="select" codeType="EAZ132" hidden="true"/>
				<odin:gridColumn header="组织ID" width="50" dataIndex="aaz001"
					 edited="false" editor="text" hidden="true"/>
				<odin:gridColumn header="组织银行帐号ID" width="50" dataIndex="aaz311"
					 edited="false" editor="text" hidden="true"/>
				<odin:gridColumn id="yes" header="帐号用途" width="200" dataIndex="aaa082"
				     editor="select" codeType="AAA082" />
				<odin:gridColumn header="开户名" width="150" dataIndex="aae009"
					 edited="true" editor="text" />
				<odin:gridColumn header="开户银行" width="200" dataIndex="aae008"
					 edited="true" editor="text" />
				<odin:gridColumn header="银行帐号" width="150" dataIndex="aae010"
					 edited="true" editor="text" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	        {
             data:[]
            }
            </odin:gridJsonData>
		</odin:editgrid>
    <odin:groupBoxNew contentEl="div_grid1" property="mygrid1" collapsible="false"></odin:groupBoxNew>
    
<odin:hidden property="eab010" value="0"/>
<odin:hidden property="delData"/>
<odin:hidden property="flag" value="0" />
<odin:hidden property="judge" value="0"/>
<odin:hidden property="aab030_"/>
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	Ext.getCmp('mygroupBox').hide();
	Ext.getCmp('mygroupBox1').hide();
	Ext.getCmp('mygrid1').hide();
	if(MDParam.param2=='2'){  //模块参数2的值为2时，进行以下操作
		document.all.flag.value = 1;
	    Ext.getCmp('mygrid1').show();
		Ext.getCmp('mygroupBox1').show();
		Ext.getCmp('mygroupBox2').hide();
	}
	if(MDParam.param2=='3'){  //模块参数2的值为3时，进行以下操作
		document.all.flag.value = 1;
	    Ext.getCmp('mygrid1').show();
		Ext.getCmp('mygroupBox1').show();
		Ext.getCmp('mygroupBox2').show();
	}
});

</script>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

