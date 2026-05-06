<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>退费</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="returnpremium.js"></script>
<script type="text/javascript" src="getAcn2AndAc43ByAcc001Stub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="getDYStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />
<odin:form  action="/com/insigma/siis/local/module/cooperativemedicalcare/returnpremium/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
<odin:hidden property="aae030"/>
	<odin:groupBox title="业务信息">
			<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="aab033" label="征收方式" codeType="AAB033" value="7" onchange="getEaa035" editor="fasle" required="true"/>
					<odin:select property="eaa035" label="缴费方式" codeType="EAA035" editor="fasle"  value="2"/>
				</tr>
				<tr>
					<odin:select property="eaz133" label="汇总方式" codeType="EAZ133" value="2" editor="fasle" required="true"/>
					<odin:select  property="eaz040" label="退还原因" data="['1', '重复参保'],['2', '死亡'],['7', '残疾人'],['5', '低保'],['6', '低保边缘户'],['8', '计生特殊家庭'],['9', '困境儿童'],['4', '业务操作错误']"  editor="fasle" required="true" onchange = "setchange"/>

				</tr>
				<tr>
				   
				   <odin:textEdit property="aae009"  label="开户名"   />
				   <odin:textEdit property="aae136"  label="身份证"   />
				</tr>
				<tr>
			     <odin:select property="aae008"  label="开户银行"   codeType="AAE008"/>
			    
                 <odin:textEdit property="aae010"  label="银行帐号"    />
			   </tr>
			   <tr>
                 <odin:textEdit property="aae013"  label="备注"  colspan="5"  size="103"/>
			   </tr>
			</table>
			</odin:groupBox>
		<div id="div2">
		<table width="100%" border="0" bgcolor="#99CCFF" cellpadding="0" cellspacing="1">
			<tr bgcolor="#ffffff">
				<td rowspan="2" width="10%">
				<div align="center"><font style="font-size: 12px"></font>死亡时间</div>
				</td>
				<td colspan="2" align="left" width="45%">
				<table>
					<tr>
						<odin:dateEdit property="deathtime" label="&nbsp;&nbsp" width="235" maxlength="10" format='Ymd' />
					</tr>
				</table>
				</td>
			</tr>
			</table>
		</div>
		<odin:groupBoxNew contentEl="div2" property="mygroupBox1" title="死亡时间" collapsible="true"></odin:groupBoxNew>



<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae008" codeType="aae008" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic030" codeType="eic030" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="eic031" codeType="eic031" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aae011" codeType="aae011" ></odin:gridSelectColJs> 
		
		<odin:gridSelectColJs name="eac136" codeType="AAA156" ></odin:gridSelectColJs> 
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>
 			<odin:separator/>
<!-- 			<odin:buttonForToolBar text="全部导出" handler="expPersonInfo"></odin:buttonForToolBar>-->
<!-- 			<odin:separator/>-->
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>
<!-- 			<odin:separator/>-->
<!-- 			<odin:buttonForToolBar text="统计(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" isLast="true"/>-->
		</odin:toolBar>
		
		<odin:editgrid property="list"  title="查询结果"  pageSize="1" isFirstLoadData="false" autoFill="false" forceNoScroll="false" 
			width="775" height="450"  url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">	
			      <odin:gridDataCol name="check"/>
			
				<odin:gridDataCol name="aac001" />
				
				<odin:gridDataCol name="aac003"></odin:gridDataCol>
				<odin:gridDataCol name="aac004"></odin:gridDataCol>
				<odin:gridDataCol name="aae135"></odin:gridDataCol>
				<odin:gridDataCol name="eac130"></odin:gridDataCol>
				<odin:gridDataCol name="eac131"></odin:gridDataCol>
				<odin:gridDataCol name="eac132"></odin:gridDataCol>
				<odin:gridDataCol name="aae003"></odin:gridDataCol>
				
				<odin:gridDataCol name="aae022"></odin:gridDataCol>
				<odin:gridDataCol name="aae024" isLast="true"></odin:gridDataCol>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
		 		<odin:gridRowNumColumn width="10"/>
		 		<odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check" editor="checkbox"  edited="true"/>
		 		<odin:gridColumn  header="人员内码" dataIndex="aac001" width="55"  hidden="true"/>
		 		<odin:gridColumn header="征收年月" dataIndex="aae003" width="90"></odin:gridColumn>
		 		<odin:gridColumn header="姓名" dataIndex="aac003" width="90"></odin:gridColumn>
		 		<odin:gridColumn header="性别" dataIndex="aac004" width="90" codeType="AAC004" ></odin:gridColumn>
		 		<odin:gridColumn header="身份证号码" dataIndex="aae135" width="140"></odin:gridColumn>
		 		<odin:gridColumn header="镇/街道" dataIndex="eac130" width="90" codeType="EAC130" ></odin:gridColumn>
		 		<odin:gridColumn header="村/社区" dataIndex="eac131" width="90" codeType="EAC131" ></odin:gridColumn>
		 		<odin:gridColumn header="组" dataIndex="eac132" width="60" ></odin:gridColumn>
		 		<odin:gridColumn header="个人应缴金额" dataIndex="aae022" width="90"  ></odin:gridColumn>
		 		<odin:gridColumn header="财政应拨款金额" dataIndex="aae024" width="90" isLast="true" ></odin:gridColumn>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:editgrid>

</odin:form>
<script>
Ext.onReady(function(){
		Ext.getCmp('mygroupBox1').collapse();	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


