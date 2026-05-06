<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InspectReg.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getAb58InfoStub.js"></script>
<script type="text/javascript" src="getNoAccountStub.js"></script>
<script type="text/javascript" src="getAaz306ByAaz001Stub.js"></script>
<script type="text/javascript"
	src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
	<odin:form
		action="/com/insigma/siis/local/module/organizationmgmt/inspectreg/SaveAction.do?method=save" method="post">
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:buttonForToolBar text="打印单据" />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave"/>
		</odin:toolBar>
		<br>
		<br>
		<odin:groupBox title="单位搜索">
		<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" selectFailure="orgSearch" dispWidth="300"/>
			   </tr>
		</table>	
		</odin:groupBox>
             <odin:groupBox title="单位基本信息">
					<table border="0" id="myform1" align="center" width="97%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut />
						
						<tr>
							<odin:textEdit property="aae007" label="邮政编码" readonly="true"/>
							<odin:textEdit property="aae006" label="单位地址" colspan="3" size="" readonly="true" />
						</tr>
						<tr>
							<odin:select property="aab019" label="单位类型" codeType="AAB019"
								readonly="true" />
							<odin:select property="aab020" label="经济类型" codeType="AAB020"
								readonly="true" />
							<odin:textEdit property="aab003" label="组织机构编码" readonly="true" />
						</tr>
						<tr>
							<odin:select property="aab023" label="主管部门" codeType="AAB023"
								readonly="true" />
							<odin:select property="aab021" label="隶属关系" codeType="AAB021"
								readonly="true" />
							<odin:select property="aab022" label="所属行业" codeType="AAB022"
								readonly="true" />
						</tr>
					</table>
				</odin:groupBox>
			 <odin:groupBox title="社保登记证信息">
					<table border="0" id="myform1" align="center" width="97%"
						cellpadding="0" cellspacing="0">
						<tr>
							<odin:textEdit property="aabbbb" label="单位名称" readonly="true" />
							<odin:textEdit property="aae006_reg" label="单位地址" colspan="4"
								size="50" readonly="true" />
						</tr>
						<tr>
							<odin:select property="aab019_reg" label="单位类型" codeType="AAB019"
								readonly="true" />
							<odin:textEdit property="aae045" label="法定代表人" readonly="true" />
							<odin:textEdit property="aae053_reg" label="组织机构编码"
								readonly="true" />
						</tr>
						<tr>
							<odin:select property="aab452" label="登记证发放" codeType="AAB452"
								readonly="true"/>
							<odin:textEdit property="aaz198" label="发证机构" readonly="true" />
							<odin:dateEdit property="aab036" label="发证日期" readonly="true" />
						</tr>
						<tr>
							<odin:textEdit property="aab038" label="有效期限" readonly="true" />
							<odin:textEdit property="aab002" label="登记证号" readonly="true" />
						</tr>
					</table>
				</odin:groupBox> 
				<odin:groupBox title="单位年检信息">
						<table border="0" id="myform1" align="center" width="97%"
							cellpadding="0" cellspacing="0">
							<tr>
								<odin:hidden property="aaz306" />
								<odin:dateEdit property="aae001" label="&nbsp;&nbsp;&nbsp;&nbsp;年度" format="Y-m-d" onchange="checkAae001(this)" required="true"
									invalidText="年度不能为空"></odin:dateEdit>
								<odin:select property="aab341" label="年检情况" required="true"
									invalidText="年检情况不能为空" codeType="AAB341" disabled="false" />
								<odin:textEdit property="aae013" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;备注" disabled="false" maxlength="100"/>
							</tr>
							<tr>
							</tr>
						</table>
				</odin:groupBox>
				
		 <odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
		 <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
		 <odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
		 <odin:gridSelectColJs name="eaa035" codeType="EAA035" ></odin:gridSelectColJs>
		 <odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
		  <odin:editgrid property="grid1" autoFill="false" title="单位欠缴信息" groupCol="险种分组" counting="true" grouping="true" width="778" height="300">
			<odin:gridJsonDataModel>
			   <odin:gridDataCol name="aaa121"/>
			   <odin:gridDataCol name="aae140"/>
			   <odin:gridDataCol name="aab033"/>
			   <odin:gridDataCol name="eaa035"/>
			   <odin:gridDataCol name="aab119" />
			   <odin:gridDataCol name="aae078" />
			   <odin:gridDataCol name="险种分组" isLast="true"/>
			   
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			  <odin:gridColumn  header="业务类型" dataIndex="aaa121"  codeType="AAA121" editor="select" edited="false" width="100"/>
			  <odin:gridColumn  header="险种类型" dataIndex="aae140"  codeType="AAE140" editor="select" edited="false" width="100"/>
			  <odin:gridColumn  header="征收方式" dataIndex="aab033"  codeType="AAB033" editor="select" edited="false" width="100"/>
			  <odin:gridColumn  header="缴费方式" dataIndex="eaa035"  codeType="EAA035" editor="select" edited="false" width="105"/>
			  <odin:gridColumn  header="应征人数" dataIndex="aab119"  width="100"/>
			  <odin:gridColumn  header="足额到账标志" dataIndex="aae078"  codeType="AAE078" editor="select" edited="false" width="100"/>
			  <odin:gridColumn hidden="true" dataIndex="险种分组" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
			        {
				        data:[]
				    }
			</odin:gridJsonData>		
		</odin:editgrid>
			
		
	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

