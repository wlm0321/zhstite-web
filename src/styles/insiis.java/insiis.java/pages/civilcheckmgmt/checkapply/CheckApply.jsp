<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政核对申请</title>
<odin:head/>
<script type="text/javascript" src="changeHkc009Stub.js"></script>
<script type="text/javascript" src="CheckApply.js"></script>
<script type="text/javascript" src="check.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/basejs/imagebase.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="takeInfoStub.js"></script>
<script type="text/javascript" src="checkConditionStub.js"></script>
<script type="text/javascript" src="takeMedExpensesStub.js"></script>
<script type="text/javascript" src="jttakeMedExpensesStub.js"></script>
<script type="text/javascript" src="getImanAcceptNoStub.js"></script>
<script type="text/javascript" src="produceHdpcStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:SysParam/>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
    <odin:keyMapItem key="I" alt="true"  fn="openIman"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>



<table> 
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="业务影像(<U>I</U>)"  handler="openIman" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="getImanNo1" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/checkapply/SaveAction.do?method=save" method="post">
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="申请人信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:hidden property="bxyxqBZ" value = "0"/>
				    <odin:hidden property="checktest" value = "0"/>
				    <odin:hidden property="cmflag" value="1"/><!--  是否检测报销标准  -->
				    <!--<odin:hidden property="aae030"/>
				    <odin:hidden property="aae031"/>
				    --><odin:textEdit property="aac003" label="姓名" readonly="true"/>
				    <odin:select property="aac004" label="性别" codeType="AAC004" readonly="true"/>
				    <odin:textEdit property="aae135" label="身份证" readonly="true"/>
				    <odin:hidden property="eac001"/>
				    <odin:hidden property="aac006"/>
				    <odin:hidden property="hkc001"/>
				    <odin:hidden property="expsum1"/>
				    <odin:hidden property="expsum2"/>
				    <odin:hidden property="aae030a"/>
				    <odin:hidden property="aae031a"/>
				    <odin:hidden property="hkc505"/>
				    <odin:hidden property="imanaddress"/>
				    <odin:hidden property="acceptno"/>
				</tr>
				<tr>    
					<odin:select property="aab301" label="区" codeType="AAB301" filter=" aaa102 in('330402','330403','330411') "  required="true" editor="false" onchange="getEab009"></odin:select>
					<odin:select property="eab009" label="镇/街道" codeType="EAB009" filter=" aaa102 not in('102','104','106','107','203') " required="true" editor="false" onchange="getEab030"></odin:select>
					<odin:select property="eab030" label="村/社区" codeType="EAB030" required="true" editor="false"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc142" label="核对类别" required="true" codeType="HKC142" onchange="javascript:checkEnterCondition();"></odin:select>
		   			<odin:select property="hkc187" label="是否集中供养" disabled="false" codeType="HKC187" ></odin:select>
		   			<odin:select property="hkc017" label="住房结构" editor="false"  codeType="HKC017"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc070" label="户主姓名" required="true"></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证" required="true"></odin:textEdit>
		   			<odin:select property="hkc013" label="家庭户口" editor="false" required="true" codeType="HKC013" ></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc014" label="家庭总人口" decimalPrecision="0" maxlength="2" readonly="true" onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:select property="hkc015" label="困难类型" editor="false" required="true" codeType="HKC015"></odin:select>
		   			<odin:select property="hkc016" label="住房性质" editor="false" required="true" codeType="HKC016"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="aae006" label="家庭住址" required="true" colspan="4" width="415"/>
		   		    <odin:textEdit property="hkc165" label="联系电话" />
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc018" label="住房总面积" decimalPrecision="2" maxlength="8" required="true"  onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:numberEdit property="hkc019" label="人均使用面积" decimalPrecision="2" maxlength="8" value="0.00" required="true" ></odin:numberEdit>
		   			<odin:numberEdit property="hkc166" label="邮政编码" maxlength="6" decimalPrecision="0" />
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc188" label="低保、援助证号"   ></odin:textEdit>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc021" colspan="6" maxlength="500"  label="致贫原因" rows="4"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc022" colspan="6" maxlength="500"  label="家庭备注" rows="4"></odin:textarea>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>

<tr>
<td>
<div id="civil_applyinfo">
	   <odin:groupBox title="低保,低收入信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<tr>
	   		 	<odin:select property="hkc009" label="申请类别" editor="false" codeType="HKC009" filter="aaa102 in('1','2','3','4','5','6')" onchange="changeHkc009Value"></odin:select>
	   		 
	   				<odin:select property="hkc010" label="家庭类别"  codeType="HKC010"></odin:select>
	   				<odin:select property="hkc012" label="低保类型"  codeType="HKC012"></odin:select>
	   			
		   	</tr>
		   	<tr id="shuibiao">
	   		 	<odin:textEdit property="hkc700" label="水表号"  ></odin:textEdit>
	   			<odin:textEdit property="hkc701" label="水表户主姓名"  ></odin:textEdit>
	   			<odin:textEdit property="hkc702" label="水表户主身份证"  ></odin:textEdit>
		   	</tr>
		   </table>
		</odin:groupBox>
</div>
<div id="civil_payinfo">
	   <odin:groupBox title="银行发放信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<tr>
				<odin:textEdit property="hkc200" label="银行卡开户人姓名"></odin:textEdit>	
				<odin:select property="aae008" label="发放银行" editor="false" filter=" aaa102 in('1000','2020','3000','4000','5000','6000','7000','9100','9300')" codeType="AAE008"></odin:select>
				<odin:textEdit property="aae010" label="银行账号"></odin:textEdit>
				
			</tr>
			<tr>
				
				<odin:textEdit property="hkc301" label="银行卡开户人身份证"></odin:textEdit>
			</tr>
		   </table>
		</odin:groupBox>
</div>
</td>
</tr>


<tr>
<td>
<div style="display:none; width:10px; height:1px;" id="grid3_s">

<odin:groupBox title="查询条件">
	<table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:dateEdit property="ake010S" label="开始时间"   onkeydown="doTab(this)" onblur="doTime(this)" />
			<odin:dateEdit property="ake010E" label="结束时间" onkeydown="doTab(this)" onblur="doAke010(this)" />
			<td colspan="2"><odin:button text="查询" handler="OnchangeForQuery" /></td>
		</tr>
		<tr>
			<odin:numberEdit property="expsum" label="报销金额" readonly="true" ></odin:numberEdit>
			<odin:textEdit property="bxzq" label="报销周期" maxlength="50" readonly="true" readonly="true"/>
			<td colspan="2"><odin:button text="设为周期" handler="shezhi" /></td>
		</tr>
		<tr>
			<odin:select property="jcbxbz" label="报销标准" data="['0','不检测'],['1','检测']" value="1" editor="false" onchange="changeJcbxbz" readonly="true"></odin:select>
		</tr>
		<tr>
			<td width="356" align="left" valign="top" colspan="6">
				<div style="display:none; width:10px; height:1px;" id="grid3"></div>
			</td>
		</tr>
	</table>	
</odin:groupBox>
<odin:toolBar property="myToolBarExp">
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=red>■</font>红色:已经报销费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=yellow>■</font>黄色:上报未选费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=blue>■</font>蓝色:审批期间新增"></odin:textForToolBar>
  <odin:fill></odin:fill>		
  <odin:separator />
 <odin:buttonForToolBar text="导出"  isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>  

</div>
</td>
</tr>

<tr>
<td>
<div style="display:none; width:10px; height:1px;" id="grid4_s">

<odin:groupBox title="查询条件">
	<table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:dateEdit property="ake010ST" label="开始时间"   onkeydown="doTabA(this)" onblur="doTimeA(this)" />
			<odin:dateEdit property="ake010ET" label="结束时间" onkeydown="doTabA(this)" onblur="doAke010A(this)" />
			<td colspan="2"><odin:button text="查询" handler="OnchangeForQueryA" /></td>
		</tr>
		<tr>
			<odin:numberEdit property="expsuma" label="报销金额" readonly="true" ></odin:numberEdit>
			<odin:textEdit property="yjzfy" label="已救助费用" ></odin:textEdit>
		</tr>
		<tr>
			<td width="356" align="left" valign="top" colspan="6">
				<div style="display:none; width:10px; height:1px;" id="grid4"></div>
			</td>
		</tr>
	</table>	
</odin:groupBox>
<odin:toolBar property="myToolBarExpA">
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=red>■</font>红色:已经报销费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=yellow>■</font>黄色:上报未选费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=blue>■</font>蓝色:审批期间新增"></odin:textForToolBar>
  <odin:fill></odin:fill>		
  <odin:separator />
 <odin:buttonForToolBar text="导出"  isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>  
</div>
</td>
</tr>


<tr>
<td>
<div style="display:none; width:10px; height:1px;" id="grid5_s">
<odin:groupBox title="手工输入">
	<table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:numberEdit property="expsumb" label="报销金额" readonly="true" ></odin:numberEdit>
			<td colspan="2"><odin:button text="统计" handler="sum" /></td>
		</tr>
		<tr>
			<td width="356" align="left" valign="top" colspan="6">
				<div style="display:none; width:10px; height:1px;" id="grid5"></div>
			</td>
		</tr>
	</table>	
</odin:groupBox>
<odin:toolBar property="myToolBarExpB">
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=red>■</font>红色:已经报销费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=yellow>■</font>黄色:上报未选费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=blue>■</font>蓝色:审批期间新增"></odin:textForToolBar>
  <odin:fill></odin:fill>		
  <odin:separator />
  <odin:buttonForToolBar text="删除" handler="doDel" iconCls="iconToolBarBtnRemove"/>
  <odin:separator />
  <odin:buttonForToolBar text="增加" handler="doAdd" iconCls="iconToolBarBtnAdd"/>
  <odin:separator />
  <odin:buttonForToolBar text="导出"  isLast="true"></odin:buttonForToolBar> 
</odin:toolBar> 
</div>
</td>
</tr>


<tr>
<td>
<div style="display:none; width:10px; height:1px;" id="grid_jtcy">
     <odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="增加" handler="openEmpInfoCommonQuery" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
   	<odin:gridSelectColJs name="hkc023" codeType="HKC023"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aae144" codeType="AAE144"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc026" codeType="HKC026"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc025" codeType="HKC025"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc073" codeType="HKC073"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc027" codeType="AAC017"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc028" codeType="HKC028"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc029" codeType="HKC029"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="aac011" codeType="AAC011"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc030" codeType="HKC030"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc032" codeType="HKC032"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc033" codeType="HKC033"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc034" codeType="HKC034"></odin:gridSelectColJs>
   	<odin:gridSelectColJs name="hkc168" codeType="HKC168"></odin:gridSelectColJs>
	<odin:editgrid  property="gridItem" topBarId="myToolBar1" title="家庭成员信息"  width="780" height="200" autoFill="false" afteredit="aftereditgird">
		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="aaa"/>
		  <odin:gridDataCol name="hkc023" />
		  <odin:gridDataCol name="aae144"/>
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aae135"/>
		  <odin:gridDataCol name="age"/>
		  <odin:gridDataCol name="aac006"/>
		  <odin:gridDataCol name="aac004"/>
		  <odin:gridDataCol name="hkc073"/>
		  <odin:gridDataCol name="hkc026"/>
		  <odin:gridDataCol name="hkc025"/>
		  <odin:gridDataCol name="hkc027"/>
		  <odin:gridDataCol name="hkc028"/>
		  <odin:gridDataCol name="hkc167"/>
		  <odin:gridDataCol name="hkc168"/>
		  <odin:gridDataCol name="hkc029"/>
		  <odin:gridDataCol name="aac011"/>
		  <odin:gridDataCol name="hkc030"/>
		  <odin:gridDataCol name="hkc031"/>
		  <odin:gridDataCol name="aae044"/>
		  <odin:gridDataCol name="hkc032"/>
		  <odin:gridDataCol name="hkc033"/>
		  <odin:gridDataCol name="eac149"/>
		  <odin:gridDataCol name="hkc034" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  
		  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="操作"  dataIndex="aaa"  editor="text" edited="false" width="80"/>
		  <odin:gridColumn  header="与申请家庭关系"  dataIndex="hkc023" codeType="HKC023" editor="select" edited="false" required="true" width="80"/>
		  <odin:gridColumn  header="与户主关系"  dataIndex="aae144" codeType="AAE144" editor="select" edited="true" required="true" width="80"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" editor="text"  edited="false" width="100"/>
		  <odin:gridColumn  header="身份证" dataIndex="aae135" editor="text"  edited="false" width="100"/>
		  <odin:gridColumn  header="年龄" dataIndex="age"  editor="number" edited="false"  width="90" />
		  <odin:gridColumn  header="出生日期" dataIndex="aac006"  editor="date" edited="false" width="90" />
		  <odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false" codeType="AAC004"  width="90" /> 
		  <odin:gridColumn  header="户口性质" dataIndex="hkc073"  editor="select" edited="true" codeType="HKC073"  width="90" /> 
		  <odin:gridColumn  header="人员类别" dataIndex="hkc026"  editor="select" hidden="true" edited="true" codeType="HKC026"  width="90" />  
		  <odin:gridColumn  header="职业状态" dataIndex="hkc025"  editor="select" edited="true" codeType="HKC025"  width="90" />
		  <odin:gridColumn  header="婚姻状态" dataIndex="hkc027"  editor="select" edited="true" codeType="AAC017"  width="90" />  
		  <odin:gridColumn  header="健康状态" dataIndex="hkc028"  editor="select" edited="true" codeType="HKC028"  width="90" />
		  <odin:gridColumn  header="残疾证号" dataIndex="hkc167"  editor="text" edited="true"  width="90" />
		  <odin:gridColumn  header="残疾类型和等级" dataIndex="hkc168"  editor="select" edited="true" codeType="HKC168"  width="90" />
		  <odin:gridColumn  header="特殊类别" dataIndex="hkc029"  editor="select" edited="true" codeType="HKC029"  width="90" />
		  <odin:gridColumn  header="文化程度" dataIndex="aac011"  editor="select" edited="true" codeType="AAC011"  width="90" />
		  <odin:gridColumn  header="政治面貌" dataIndex="hkc030"  editor="select" edited="true" codeType="HKC030"  width="90" />
		  <odin:gridColumn  header="月收入" dataIndex="hkc031"  editor="number" edited="true"   width="90" />
		  <odin:gridColumn  header="工作单位" dataIndex="aae044"  editor="text" edited="true"   width="90" />
		  <odin:gridColumn  header="特定救助对象" dataIndex="hkc032"  editor="select" hidden="true" edited="true" codeType="HKC032"  width="90" />
		  <odin:gridColumn  header="医保类型" dataIndex="hkc033"  editor="select" edited="true" codeType="HKC033"  width="90" />
		  <odin:gridColumn  header="医保卡号" dataIndex="eac149"  editor="text" edited="true"   width="90" />
		  <odin:gridColumn  header="是否享受医保" dataIndex="hkc034"  editor="select" edited="true" codeType="HKC034"  width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>		
	</odin:editgrid>
</div>
</td>
</tr>


<tr>
<td>
<div style="display:none; width:10px; height:1px;" id="grid_fccl">
	<table width="100%" >
		<tr>
			<td width="380" align="left" valign="top">
				<div id="grid1"></div>
			</td>			
			<td  align="left" valign="top">
				<div id="grid2"></div>
			</td>
		</tr>
	</table>
</div>
</td>
</tr>

<tr>
	<td>
	   <div style="display:none; width:10px; height:1px;" id="grid_jrxx">
	   <odin:groupBox title="金融信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:hidden property="hkc055"/>
				    <odin:hidden property="hkc058"/>
				    <odin:hidden property="hkc059"/>
				    <odin:hidden property="hkc060"/>
				    <odin:hidden property="hkc061"/>
				    <odin:hidden property="hkc062"/>
					<odin:numberEdit property="hkc063" label="存款" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc064" label="股票" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc065" label="基金" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr> 
					<odin:numberEdit property="hkc066" label="债券" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc067" label="其他" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
		</div>
	</td>
</tr>
<tr>
	<td>
	   <div style="display:none; width:10px; height:1px;" id="grid_jtsr01">
	   <odin:groupBox title="家庭收入信息【收入说明：城镇为半年收入，农村为年收入】" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:hidden property="hkc2Data"/>
					<odin:hidden property="hk11Data"/>
					<odin:hidden property="hk12Data"/>	
					<odin:hidden property="acn67Data"/>
					<odin:numberEdit property="hkc038" label="粮 食 类" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc039" label="蔬 菜 类" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc040" label="林 果 类" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc044" label="养猪、禽类" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc042" label="水产养殖类" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc046" label="其他养殖业" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc186" label="赡养/抚养/扶养收入" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc043" label="劳动力固定性收入" decimalPrecision="2" maxlength="10" readonly="true" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc045" label="劳动力临时收入" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc047" label="经营性收入" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
					<odin:numberEdit property="hkc048" label="财产性收入" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc049" label="转移性收入" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc041" label="其它类收入" decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
		</div>
	</td>
</tr>
<tr>
	<td>
	   <div style="display:none; width:10px; height:1px;" id="grid_jtsr02">
	   <odin:groupBox title="" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:numberEdit property="hkc144" label="直接现金收入" decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:hidden property="hkc145"/>
					<odin:hidden property="hkc146"/>
					<odin:numberEdit property="hkc154" label="银行储蓄" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc155" label="其它金融性财产" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    
		   		    <odin:textEdit property="hkc156" label="户口簿号" />
		   		    <odin:textEdit property="hkc157" label="户房（地）产证号" />
		   			<odin:textEdit property="hkc158" label="住房租赁证号" />
		   		</tr>
		   		<tr>
		   			
		   			<odin:textEdit property="hkc159" label="租赁合同证明号" />
		   			<odin:textEdit property="hkc161" label="耕地面积" />
		   			<odin:textEdit property="hkc162" label="山林面积" />
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc163" label="水塘面积" />
		   			<odin:textEdit property="hkc164" label="其它面积" />
		   		</tr>
		   </table>
		</odin:groupBox>
		</div>
	</td>
</tr>
<tr>
	<td>
	   <div style="display:none; width:10px; height:1px;" id="grid_jtsr03">
	   <odin:groupBox  >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:select property="hkc090" label="收入累计月份" data="['6','6个月'],['12','12个月']" value="12" editor="false" onchange="changeHkc013"></odin:select>
					<odin:hidden property="hkc091"/>
					<odin:hidden property="hkc092"/>
					<odin:numberEdit property="hkc093" label="家庭合计收入" value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:numberEdit property="hkc094" label="年人均纯收入" value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc095" label="月人均收入" value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc176" label="待遇享受人数" value="0" required="true" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc179" label="其中孤儿数" value="0" readonly="true"></odin:numberEdit>
		   		    <odin:hidden property="hkc179_c" value="0"/>
		   		    <odin:hidden property="hkc184" value="0" /> 
				 	<odin:hidden property="hkc184_c" value="0"/>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
			   	    	<table id="div_table" style="display:none;">			   	 	
				   	 	
						 <tr>
				 		<odin:numberEdit property="hkc180" value="0" label="&nbsp;&nbsp;&nbsp;城镇人数"/>
				 		<odin:numberEdit property="hkc181" value="0" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村人数" size="26"/>
				 		<td></td>
				 		<td></td>
					 </tr>
			   	 	 </table>
			   	 	 </td>
		   		</tr>
		   		<tr>
		   		    <odin:hidden property="hkc097_c" value="0"/>
		   			<odin:numberEdit property="hkc097" label="重度残疾人数" decimalPrecision="2" maxlength="10" readonly="true" value="0"></odin:numberEdit>
					<odin:numberEdit property="hkc098" label="低保边缘户标准" decimalPrecision="2" maxlength="10" readonly="true" ></odin:numberEdit>
		   			<odin:hidden property="hkc096" /><!-- label="家庭应享受月救济金" decimalPrecision="2" maxlength="10"/> -->
				<!--	<odin:hidden property="hkc098"/>  label="低保标准" decimalPrecision="2" maxlength="10" readonly="true"/>-->
		   		</tr>
		   		<tr>
			   		<td colspan="6">
				   	    <table id="div_table2" style="display:none;">			   	 	 	
						<tr>
					 		<odin:numberEdit property="hkc182" label="城镇低保标准"/>
					 		<odin:numberEdit property="hkc183" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村低保标准" size="26"/>
					 		<td></td>
					 		<td></td>
						 </tr>
				   	 	</table>
				    </td>
			   </tr>
			  <!--   <tr>
			   		<odin:numberEdit property=" " label="现待遇金额" decimalPrecision="2" maxlength="10" required="true"></odin:numberEdit>
			   		<odin:dateEdit property="hkc178" label="初次享受低保时间" required="true"></odin:dateEdit>
			   		
			   </tr> 
			   <tr>
			   		<odin:textEdit property="aae012" label="录入人员" required="true"></odin:textEdit>
			   		<odin:dateEdit property="aae217" label="录入时间" required="true"  onkeydown="doTab(this)" onblur="doTime(this)" onchange="doTime(this)"></odin:dateEdit>
			   </tr>-->
		   </table>
		</odin:groupBox>
		</div>
	</td>
</tr>


<tr>
<td>
<div style="display:none; width:10px; height:1px;" id="grid6_s">

<odin:groupBox title="查询条件">
	<table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:dateEdit property="ake010SC" label="开始时间"   onkeydown="doTabC(this)" onblur="doTimeC(this)" readonly="true"/>
			<odin:dateEdit property="ake010EC" label="结束时间" onkeydown="doTabC(this)" onblur="doAke010C(this)" />
			<td colspan="2"><odin:button text="查询" handler="OnchangeForQueryC" /></td>
		</tr>
		<tr>
			<odin:numberEdit property="expsumC" label="报销金额" readonly="true" ></odin:numberEdit>
			<odin:textEdit property="bxzqC" label="报销周期" maxlength="50" readonly="true" readonly="true"/>
			<td colspan="2"><odin:button text="设为周期" handler="shezhiC" /></td>
		</tr>
		<tr>
			<odin:select property="jcbxbzC" label="报销标准" data="['0','不检测'],['1','检测']" value="1" editor="false" onchange="changeJcbxbz" readonly="true"></odin:select>
		</tr>
		
		<tr id="jxxf1">
			<odin:textEdit property="tsyylb" label="特殊医药费类别" width="600" colspan="4"></odin:textEdit>
		</tr>
		<tr id="jxxf2">
			<odin:textEdit property="qtyl" label="其他医疗救助" width="600" colspan="4"></odin:textEdit>
		</tr>
		<tr id="qtyl">
			<odin:numberEdit property="tsyyfy" label="特殊医药费费用" value="0" onchange="tschange()"></odin:numberEdit>
			<odin:numberEdit property="qtylje" label="其他医疗救助金额" value="0" onchange="qtchange()"></odin:numberEdit>
		</tr>
		
		<tr id="gxzc1">
			<odin:numberEdit property="jxxf" label="就学学费" onchange="jxchange()" value="0"></odin:numberEdit>
			<odin:numberEdit property="gxzc" label="家庭刚性支出"  readonly="true"></odin:numberEdit>
			<td colspan="2"><odin:button text="查询" handler="chaxun" /></td>
		</tr>
		<tr>
			<td width="356" align="left" valign="top" colspan="6">
				<div style="display:none; width:10px; height:1px;" id="grid6"></div>
			</td>
		</tr>
	</table>	
</odin:groupBox>
<odin:toolBar property="myToolBarExpC">
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=red>■</font>红色:已经报销费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=yellow>■</font>黄色:上报未选费用"></odin:textForToolBar>
  <odin:separator />
  <odin:textForToolBar text="<font size=4 color=blue>■</font>蓝色:审批期间新增"></odin:textForToolBar>
  <odin:fill></odin:fill>		
  <odin:separator />
 <odin:buttonForToolBar text="导出"  isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>  

</div>
</td>
</tr>

</table>
<odin:toolBar property="myToolBar2">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="增加" handler="openEmpInfoHouseQuery" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>		
<odin:editgrid  property="gridItem2" applyTo="grid1"  topBarId="myToolBar2" title="房产信息"  width="390" height="150" autoFill="false" afteredit="aftereditgird2">
	<odin:gridDataModel>
	  <odin:gridDataCol name="aaa" />
	  <odin:gridDataCol name="aae019" />
	  <odin:gridDataCol name="hkc307" />
	  <odin:gridDataCol name="hkc308"/>
	  <odin:gridDataCol name="hkc058"/>
	  <odin:gridDataCol name="hkc331"/>
	  <odin:gridDataCol name="hkc332"  isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  header="操作"  dataIndex="aaa"  editor="text" edited="false" width="60" />
	  <odin:gridColumn  header="房产价值(万元)"  dataIndex="aae019" width="90"/>
	  <odin:gridColumn  header="坐落地址"  dataIndex="hkc307" width="120"/>
	  <odin:gridColumn  header="房屋类型"  dataIndex="hkc308" width="120"/>
	  <odin:gridColumn  header="房产用途"  dataIndex="hkc058" width="150"/>
	  <odin:gridColumn  header="面积"  dataIndex="hkc331" width="120"/>
	  <odin:gridColumn  header="房屋产权人"  dataIndex="hkc332" width="120" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>		
</odin:editgrid>
 <odin:toolBar property="myToolBar3">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="增加" handler="openEmpInfoCarQuery" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>		
<odin:editgrid  property="gridItem3" applyTo="grid2" topBarId="myToolBar3" title="车辆信息"  width="390" height="150" autoFill="false" afteredit="aftereditgird3">
	<odin:gridDataModel>
	  <odin:gridDataCol name="aaa" />
	  <odin:gridDataCol name="aae019" />
	  <odin:gridDataCol name="hkc060" />
	  <odin:gridDataCol name="hkc061"/>
	  <odin:gridDataCol name="hkc062"/>
	  <odin:gridDataCol name="hkc333"/>
	  <odin:gridDataCol name="hkc334"  isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  header="操作"  dataIndex="aaa"  editor="text" edited="false" width="60"/>
	  <odin:gridColumn  header="车辆价值(万元)"  dataIndex="aae019" width="90"/>
	  <odin:gridColumn  header="品牌"  dataIndex="hkc060" width="120"/>
	  <odin:gridColumn  header="号码"  dataIndex="hkc061" width="120"/>
	  <odin:gridColumn  header="用途"  dataIndex="hkc062" width="150"/>
	  <odin:gridColumn  header="排量"  dataIndex="hkc333" width="120"/>
	  <odin:gridColumn  header="车辆产权人"  dataIndex="hkc334" width="120" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	        data:[]
	    }
	</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="gridexpC" applyTo="grid6" topBarId="myToolBarExpC" title="费用明细信息" width="755" height="300" counting="true" grouping="true" groupCol="aac003" autoFill="false" >
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aaz001"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="eac001"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae044"/>
		<odin:gridDataCol name="ekb065"/>
		<odin:gridDataCol name="ekb066"/>
		<odin:gridDataCol name="aaz308"/>
		<odin:gridDataCol name="yljz"/>
		<odin:gridDataCol name="aaz216"/>
		<odin:gridDataCol name="aae283"/>
		<odin:gridDataCol name="aaz217"/>
		<odin:gridDataCol name="expcla"/>
		<odin:gridDataCol name="akc194" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridRowNumColumn />
	  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="gridexpC" editor="checkbox" checkBoxClick="checksumC" checkBoxSelectAllClick="checksumallC" edited="true"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>    
		<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="80" hidden="true"/>                                                                                 																																														   
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" />                                                                                      																																														
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>  
		<odin:gridColumn  header="医疗机构" dataIndex="aae044" width="100"/>  																																		                                                                                                                                           																																														
		<odin:gridColumn  header="自负费用" dataIndex="ekb065" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="false"/> 
		<odin:gridColumn  header="自费费用" dataIndex="ekb066" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="false" />  
		<odin:gridColumn  header="人员医疗结算时间ID" dataIndex="aaz308" hidden="true" width="100" /> 
		<odin:gridColumn  header="医疗救助是否报销" dataIndex="yljz" width="100"/>
		<odin:gridColumn  header="人员医疗结算ID" dataIndex="aaz216" hidden="true" width="100"/> 
		<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="100"/> 
		<odin:gridColumn  header="医疗机构ID" dataIndex="aaz217" hidden="true" width="100"/> 
		<odin:gridColumn  header="明细分类" dataIndex="expcla" hidden="true" width="100"/> 
    	<odin:gridColumn  header="费用结算时间" dataIndex="akc194"  isLast="true" width="150"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>	
	</odin:editgrid>
	<odin:editgrid property="gridexp" applyTo="grid3" topBarId="myToolBarExp" title="费用明细信息" width="755" height="300" counting="true" grouping="true" groupCol="aac003" autoFill="false" >
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aaz001"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="eac001"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae044"/>
		<odin:gridDataCol name="ekb065"/>
		<odin:gridDataCol name="aaz308"/>
		<odin:gridDataCol name="aaz216"/>
		<odin:gridDataCol name="aae283"/>
		<odin:gridDataCol name="aaz217"/>
		<odin:gridDataCol name="expcla"/>
		<odin:gridDataCol name="akc194" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridRowNumColumn />
	  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="gridexp" editor="checkbox" checkBoxClick="checksum" checkBoxSelectAllClick="checksumall" edited="true"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>    
		<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="80" hidden="true"/>                                                                                 																																														   
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" />                                                                                      																																														
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>  
		<odin:gridColumn  header="医疗机构" dataIndex="aae044" width="100"/>  																																		                                                                                                                                           																																														
		<odin:gridColumn  header="自负费用" dataIndex="ekb065" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="false"/>  
		<odin:gridColumn  header="人员医疗结算时间ID" dataIndex="aaz308" hidden="true" width="100" /> 
		<odin:gridColumn  header="人员医疗结算ID" dataIndex="aaz216" hidden="true" width="100"/> 
		<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="100"/> 
		<odin:gridColumn  header="医疗机构ID" dataIndex="aaz217" hidden="true" width="100"/> 
		<odin:gridColumn  header="明细分类" dataIndex="expcla" hidden="true" width="100"/> 
    	<odin:gridColumn  header="费用结算时间" dataIndex="akc194"  isLast="true" width="150"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>	
	</odin:editgrid>
	
	<odin:editgrid property="gridexpa" applyTo="grid4" topBarId="myToolBarExpA" title="费用明细信息" width="755" height="300" counting="true" grouping="true" groupCol="aac003" autoFill="false" afteredit="tjbxje">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aaz001"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="eac001"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae044"/>
		<odin:gridDataCol name="ekb065"/>
		<odin:gridDataCol name="bxbl" />
		<odin:gridDataCol name="aaz308"/>
		<odin:gridDataCol name="aaz216"/>
		<odin:gridDataCol name="aae283"/>
		<odin:gridDataCol name="aaz217"/>
		<odin:gridDataCol name="expcla"/>
		<odin:gridDataCol name="akc194" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridRowNumColumn />
	  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="gridexpa" editor="checkbox" checkBoxClick="checksum" checkBoxSelectAllClick="checksumall" edited="true"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>    
		<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="80" hidden="true"/>                                                                                 																																														   
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>                                                                                      																																														
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>  
		<odin:gridColumn  header="医疗机构" dataIndex="aae044" width="100"/>  																																		                                                                                                                                           																																														
		<odin:gridColumn  header="自负费用" dataIndex="ekb065" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="false"/>   
		<odin:gridColumn  header="报销比例"  dataIndex="bxbl" width="80" editor="number" decimalPrecision="2" maxLength="4" maxValue="1" minValue="0" required="false" edited="true"/>
		<odin:gridColumn  header="人员医疗结算时间ID" dataIndex="aaz308" hidden="true" width="100"/> 
		<odin:gridColumn  header="人员医疗结算ID" dataIndex="aaz216" hidden="true" width="100"/> 
		<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="100"/> 
		<odin:gridColumn  header="医疗机构ID" dataIndex="aaz217" hidden="true" width="100"/> 
		<odin:gridColumn  header="明细分类" dataIndex="expcla" hidden="true" width="100"/> 
    	<odin:gridColumn  header="费用结算时间" dataIndex="akc194"  isLast="true" width="150"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>	
	</odin:editgrid>
	
	<odin:editgrid property="gridexpb" applyTo="grid5" topBarId="myToolBarExpB" title="费用明细信息" width="755" height="300" counting="true" grouping="true" groupCol="aac003" autoFill="false" sm = "row" beforeedit="doReady" afteredit="tjbxje">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aaz001"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="eac001"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae044"/>
		<odin:gridDataCol name="ekb065"/>
		<odin:gridDataCol name="bxbl" />
		<odin:gridDataCol name="aaz308"/>
		<odin:gridDataCol name="aaz216"/>
		<odin:gridDataCol name="aae283"/>
		<odin:gridDataCol name="aaz217"/>
		<odin:gridDataCol name="expcla"/>
		<odin:gridDataCol name="hkc335"/>
		<odin:gridDataCol name="akc194" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridRowNumColumn />
	  	<odin:gridColumn  header="selectall" dataIndex="check" gridName="gridexpb" editor="checkbox" checkBoxClick="checksum" checkBoxSelectAllClick="checksumall" edited="true"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true" editor="number" edited="true"/>    
		<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="80" hidden="true" editor="number" edited="true"/>                                                                                 																																														   
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50" editor="text" edited="true"/>                                                                                      																																														
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80" editor="number" edited="true"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150" editor="number" edited="true"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100" editor="text" edited="true"/>  
		<odin:gridColumn  header="医疗机构" dataIndex="aae044" width="100" editor="text" edited="true"/>  																																		                                                                                                                                           																																														
		<odin:gridColumn  header="自负费用" dataIndex="ekb065" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="true"/>   
		<odin:gridColumn  header="报销比例"  dataIndex="bxbl" width="80" editor="number" decimalPrecision="2" maxLength="4" maxValue="1" minValue="0" required="false" edited="true"/>
		<odin:gridColumn  header="人员医疗结算时间ID" dataIndex="aaz308" hidden="true" width="100" editor="number" edited="true"/> 
		<odin:gridColumn  header="人员医疗结算ID" dataIndex="aaz216" hidden="true" width="100" editor="number" edited="true"/> 
		<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" width="100" editor="number" edited="true"/> 
		<odin:gridColumn  header="医疗机构ID" dataIndex="aaz217" hidden="true" width="100" editor="number" edited="true"/> 
		<odin:gridColumn  header="明细分类" dataIndex="expcla" hidden="true" width="100"/> 
		<odin:gridColumn  header="明细录入编号" dataIndex="hkc335" hidden="true" width="100" editor="number" edited="true"/>
    	<odin:gridColumn  header="费用结算时间" dataIndex="akc194"  isLast="true" width="150" editor="date" edited="true"/>
    	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
			'totalCount':0,
	 		'data':[]	
		}
	</odin:gridJsonData>	
	</odin:editgrid>
</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
		document.getElementById('civil_payinfo').style.display = "none";
		document.getElementById('civil_applyinfo').style.display = "none";
		document.getElementById("grid_jtcy").style.display="";
		document.getElementById("grid_fccl").style.display="";
		document.getElementById("grid_jrxx").style.display="";
		document.getElementById("grid_jtsr01").style.display="";
		document.getElementById("grid_jtsr02").style.display="";
		document.getElementById("grid_jtsr03").style.display="";
	});
</script>
</body>
</html>

