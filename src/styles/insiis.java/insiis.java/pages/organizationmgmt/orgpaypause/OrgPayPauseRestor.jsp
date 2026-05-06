<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位缴费暂停或恢复</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="OrgPayPause.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getOrgInsureInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/orgpaypause/SaveAction.do?method=save"
		method="post">
	   <table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:buttonForToolBar text="打印单据"/>
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:groupBox title="查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="550" selectFailure="orgSearch" />
				    <odin:hidden property="aab019" name="findOrgInsureInfoForm" />
				</tr>
		    </table>		       
		</odin:groupBox>
		<div id="div1">
			<table width="100%" border="0" cellpadding="0" cellspacing="1">
				<odin:tabLayOut />
				<tr>
					<odin:textEdit property="aab030" label="税号" readonly="true"  />
					<odin:select property="aab020" label="经济类型" codeType="AAB020" invalidText="经济类型不能为空" readonly="true" />
					<odin:select property="aab023" label="主管部门" codeType="AAB023" readonly="true" />
				</tr>
				<tr>
					<odin:select property="aab022" label="所属行业" codeType="AAB022" readonly="true" />
					<odin:textEdit property="aae006" label="单位地址" readonly="true" />
					<odin:select property="aab021" label="隶属关系" codeType="AAB021" readonly="true" />
				</tr>
				<tr>
					<odin:select property="aab019" label="单位类型" codeType="AAB019"
						invalidText="单位类型不能为空" readonly="true" />
					<odin:textEdit property="aae005"
						label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;电话" maxlength="13"
						readonly="true" />
					<odin:textEdit property="aae013" label="备注" colspan="6" />
				</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="div1" property="mygroupBox1" title="单位信息" collapsible="true"></odin:groupBoxNew>

		<div id="div_grid1"></div>
		<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab051" codeType="AAB051" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
		<odin:editgrid property="ab02" applyTo="div_grid1" title="可选险种信息" width="784" height="400" sm="row" afteredit="changeDateFormat">
         <odin:gridDataModel>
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
				<odin:gridDataCol name="aab051" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="ezd001" />
				<odin:gridDataCol name="aae035" />
				<odin:gridDataCol name="aae160" />
				<odin:gridDataCol name="eaa018" />
				<odin:gridDataCol name="eaz138" />
				<odin:gridDataCol name="eac086" isLast="true" />
          </odin:gridDataModel>
          <odin:gridColumnModel>
          <odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="ab02" width="25" dataIndex="check" editor="checkbox" edited="true" checkBoxClick="checkInsure"/>
				<odin:gridColumn header="参保情况ID" width="50" dataIndex="aaz040" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="统筹区编码" width="50" dataIndex="aaa027" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="类型" width="20" dataIndex="eaz132" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="事件ID" width="30" dataIndex="aaz308" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="组织ID" width="30" dataIndex="aaz001" editor="text" edited="false" hidden="true"/>
	            <odin:gridColumn header="险种类型" width="100" dataIndex="aae140" codeType="AAE140" editor="select" edited="false"/>
	            <odin:gridColumn header="征收方式" width="100" dataIndex="aab033" codeType="AAB033" editor="select" edited="false"/>
	            <odin:gridColumn header="参保日期" width="100" dataIndex="aab050" edited="false"/>
	            <odin:gridColumn header="开始年月" width="100" dataIndex="aae030" edited="false" hidden="true"/>
	            <odin:gridColumn header="参保状态" width="100" dataIndex="aab051" codeType="AAB051" editor="select" edited="false" />
	            <odin:gridColumn header="征缴参数规则类别" width="120" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
				<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
	            <odin:gridColumn header="变更年月" width="100" dataIndex="aae035" editor="text" edited="true"  />
				<odin:gridColumn header="变更原因" width="100" dataIndex="aae160" editor="text" edited="true" />
	            <odin:gridColumn header="默认选中" width="100" dataIndex="eaa018" editor="checkbox" edited="false" hidden="true"/>
	            <odin:gridColumn header="费率绑定" width="100" dataIndex="eaz138" hidden="true"/>
	            <odin:gridColumn header="是否建账" width="100" dataIndex="eac086" editor="checkbox" edited="false" hidden="true" isLast="true" />
          </odin:gridColumnModel>	
          <odin:gridJsonData>
			  {
		          data:[]
		      }
		  </odin:gridJsonData>
		  </odin:editgrid>

<odin:hidden property="flag"/>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
	    Ext.getCmp('mygroupBox1').collapse();
		document.all.flag.value = MDParam.param2;
	});
</script>
</html>
<tags:SysParam/>
<tags:SysCalControl/>



