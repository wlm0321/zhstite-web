<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String hkc001=request.getParameter("hkc001");
	String aac001=request.getParameter("aac001");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政低保申请登记</title>
<odin:head/>
<script type="text/javascript" src="DistrictInfo.js"></script>
<script type="text/javascript" src="../checkapply/check.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar isLast="true" text="审核"  handler="audit" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/districtaudit/SaveAction.do?method=save" method="post">

<odin:tab id="tab" width="100%" tabchange="beforeTabChange" height="1830">
   <odin:tabModel>
       <odin:tabItem title="接口获取信息" id="tab1"></odin:tabItem>
       <odin:tabItem title="核对录入信息" id="tab2"></odin:tabItem>
       <odin:tabItem title="人员申请信息" id="tab3" isLast="true"></odin:tabItem>
   </odin:tabModel>
<odin:tabCont itemIndex="tab1" className="tab1">
<table width="98%" align="center" height="1800">      
<tr>
	<td>
	   <odin:groupBox title="申请人信息" >
		   	<table width="98%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:textEdit property="aac003" label="姓名" readonly="true"  />
				    <odin:select property="aac004" label="性别" codeType="AAC004"   readonly="true"/>
				    <odin:textEdit property="aae135" label="身份证" readonly="true"  />
				    <odin:hidden property="aac006"/>
				    <odin:hidden property="hkc001"/>
				</tr>
				<tr>    
					<odin:select property="aab301" label="区"   codeType="AAB301" filter=" aaa102 in('330402','330403','330411') " readonly="true" required="true" editor="false" onchange="getEab009"></odin:select>
					<odin:select property="eab009" label="镇/街道"   codeType="EAB009" readonly="true" filter=" aaa102 not in('102','104','106','107','203') " required="true" editor="false" onchange="getEab030"></odin:select>
					<odin:select property="eab030" label="村/社区"   codeType="EAB030" readonly="true" required="true" editor="false"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc142" label="核对类别" required="true"   readonly="true" codeType="HKC142" ></odin:select>
		   			<odin:select property="hkc187" label="是否集中供养" readonly="true" codeType="HKC187" ></odin:select>
		   			<odin:select property="hkc017" label="住房结构" editor="false"  readonly="true"   codeType="HKC017"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc070" label="户主姓名"   readonly="true" required="true"></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证"   readonly="true" required="true"></odin:textEdit>
		   			<odin:select property="hkc013" label="家庭户口"   editor="false" required="true" codeType="HKC013"  readonly="true"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc014" label="家庭总人口"   decimalPrecision="0" maxlength="2" readonly="true" ></odin:numberEdit>
		   			<odin:select property="hkc015" label="困难类型"   readonly="true" editor="false" required="true" codeType="HKC015"></odin:select>
		   			<odin:select property="hkc016" label="住房性质"   readonly="true" editor="false" required="true" codeType="HKC016"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="aae006" label="家庭住址"  readonly="true"  required="true" colspan="4" width="415"/>
		   		    <odin:textEdit property="hkc165" label="联系电话"  readonly="true" />
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc018" label="住房总面积"   readonly="true" decimalPrecision="2" maxlength="8" required="true"  ></odin:numberEdit>
		   			<odin:numberEdit property="hkc019" label="人均使用面积"  readonly="true"  decimalPrecision="2" maxlength="8" value="0.00" required="true" ></odin:numberEdit>
		   			<odin:numberEdit property="hkc166" label="邮政编码"  readonly="true"  maxlength="10" decimalPrecision="0" />
		   		</tr>
		   		<tr>
					<odin:textEdit property="hkc188" readonly="true" label="援助证号" />
				</tr>
		   		<tr>
		   			<odin:textarea property="hkc021" colspan="6" readonly="true" maxlength="500"  label="致贫原因" rows="4"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc022" colspan="6" readonly="true" maxlength="500"  label="家庭备注" rows="4"></odin:textarea>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>

<tr>
<td>
<div id="civil_payinfo">
	   <odin:groupBox title="支付信息" >
		   	<table width="98%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	<tr>
		   		 	<odin:select property="hkc009" label="申请类别" editor="true" readonly="true" codeType="HKC009" filter="aaa102 in('1','2','5','6')" onchange="changeHkc009Value"></odin:select>
		   			<odin:select property="hkc010" label="家庭类别" editor="true" readonly="true" codeType="HKC010"></odin:select>
		   			<odin:select property="hkc012" label="低保类型" editor="true" readonly="true" codeType="HKC012"></odin:select>
		   			
		   	</tr>
		   	<tr>
	   		 	<odin:textEdit property="hkc700" label="水表号"  ></odin:textEdit>
	   			<odin:textEdit property="hkc701" label="水表户主姓名"  ></odin:textEdit>
	   			<odin:textEdit property="hkc702" label="水表户主身份证"  ></odin:textEdit>
		   	</tr>
		   	<tr>
				<odin:textEdit property="hkc200" label="银行卡开户人姓名" readonly="true"></odin:textEdit>
				<odin:select property="aae008" label="发放银行" readonly="true" editor="false" filter=" aaa102 in('1000','3000','5000','6000','7000')" codeType="AAE008"></odin:select>
				<odin:textEdit property="aae010" label="银行账号" readonly="true"></odin:textEdit>
				
			</tr>
			<tr>
					
				<odin:textEdit property="hkc301" label="银行卡开户人姓名身份证" readonly="true"></odin:textEdit>
			</tr>
		   </table>
		</odin:groupBox>
</div>
</td>
</tr>

<tr>
	<td colspan="6">
		<div id="grid0"></div>
	</td>
</tr>
<tr>
    <td>
    <table>
    <tr>
	<td width="386" align="left" valign="top">
		<div id="grid1"></div>
	</td>			
	<td  align="left" valign="top" >
		<div id="grid2"></div>
	</td>
	</tr>
	</table>
	</td>
</tr>
<tr>	
	<td>
    <table>
    <tr>
	<td width="380" align="left" valign="top">
		<div id="grid3"></div>
	</td>			
	<td  align="left" valign="top" >
		<div id="grid4"></div>
	</td>
	</tr>
	</table>
	</td>
</tr>
<tr>	
	<td>
    <table>
    <tr>
	<td width="380" align="left" valign="top">
		<div id="grid5"></div>
	</td>			
	<td  align="left" valign="top" >
		<div id="grid6"></div>
	</td>
	</tr>
	</table>
	</td>
</tr>  
<tr>	
	<td>
    <table>
    <tr>
	<td width="760" align="left" valign="top">
		<div id="grid7"></div>
	</td>			
	</tr>
	</table>
	</td>
</tr> 
<!-- 
<tr>
	<td>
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
					<odin:numberEdit property="hkc063" label="存款" decimalPrecision="2"  readonly="true"   maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc064" label="股票" decimalPrecision="2"  readonly="true"   maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc065" label="基金" decimalPrecision="2"   readonly="true"  maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr> 
					<odin:numberEdit property="hkc066" label="债券" decimalPrecision="2"   readonly="true"  maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc067" label="其他" decimalPrecision="2"   readonly="true"  maxlength="10" ></odin:numberEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
 -->
<tr>
	<td>
	   <odin:groupBox title="家庭收入信息【收入说明：城镇为半年收入，农村为年收入】" >
		   	<table width="98%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:hidden property="hkc2Data"/>
					<odin:hidden property="hk11Data"/>
					<odin:hidden property="hk12Data"/>
					<odin:numberEdit property="hkc038" label="粮 食 类"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc039" label="蔬 菜 类"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc040" label="林 果 类"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc044" label="养猪、禽类"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc042" label="水产养殖类"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc046" label="其他养殖业"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc186" label="赡养/抚养/扶养收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   			<odin:numberEdit property="hkc041" label="其它类收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc043" label="劳动力固定性收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc045" label="劳动力临时收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc047" label="经营性收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
					<odin:numberEdit property="hkc048" label="财产性收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc049" label="转移性收入"   decimalPrecision="2" maxlength="10"  readonly="true"></odin:numberEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="" >
		   	<table width="98%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:numberEdit property="hkc144" label="直接现金收入"  readonly="true"  decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:hidden property="hkc145"/>
					<odin:hidden property="hkc146"/>
					<odin:numberEdit property="hkc154" label="银行储蓄"  readonly="true"  decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc155" label="其它金融性财产"   readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    
		   		    <odin:textEdit property="hkc156" label="户口簿号"  readonly="true"  />
		   		    <odin:textEdit property="hkc157" label="户房（地）产证号"  readonly="true"  />
		   			<odin:textEdit property="hkc158" label="住房租赁证号"  readonly="true"  />
		   		</tr>
		   		<tr>
		   			
		   			<odin:textEdit property="hkc159" label="租赁合同证明号"   readonly="true" />
		   			<odin:textEdit property="hkc161" label="耕地面积"   readonly="true" />
		   			<odin:textEdit property="hkc162" label="山林面积"   readonly="true" />
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc163" label="水塘面积"   readonly="true" />
		   			<odin:textEdit property="hkc164" label="其它面积"  readonly="true"  />
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox  >
		   	<table width="98%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:select property="hkc090" label="收入累计月份"  readonly="true"  data="['6','6个月'],['12','12个月']" value="12" editor="false" ></odin:select>
					<odin:hidden property="hkc091"/>
					<odin:hidden property="hkc092"/>
					<odin:numberEdit property="hkc093" label="家庭合计收入"  readonly="true"  value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:numberEdit property="hkc094" label="年人均纯收入"   value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc095" label="月人均收入"   value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc176" label="待遇享受人数"   value="0" required="true" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc179" label="其中孤儿数"    value="0" readonly="true"></odin:numberEdit>
		   		    <odin:hidden property="hkc179_c" value="0"/>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
			   	    	<table id="div_table" style="display:none;">			   	 	
				   	 	
						 <tr>
				 		<odin:numberEdit property="hkc180" value="0"   label="&nbsp;&nbsp;&nbsp;城镇人数"/>
				 		<odin:numberEdit property="hkc181" value="0"   label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村人数" size="26"/>
				 		<td></td>
				 		<td></td>
					 </tr>
			   	 	 </table>
			   	 	 </td>
		   		</tr>
		   		<tr>
		   		    <odin:hidden property="hkc097_c" value="0"/>
		   			<odin:numberEdit property="hkc097" label="重度残疾人数"   decimalPrecision="2" maxlength="10" readonly="true" value="0"></odin:numberEdit>
		   			<odin:numberEdit property="hkc096" label="家庭应享受月救济金" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc098" label="低保边缘户标准" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
				   	    <table id="div_table2" style="display:none;">			   	 	 	
						<tr>
					 		<odin:numberEdit property="hkc182"   label="城镇低保标准"/>
					 		<odin:numberEdit property="hkc183"   label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村低保标准" size="26"/>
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
	</td>
</tr>
</table>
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
	<odin:editgrid  property="gridItem0" title="家庭成员信息"  applyTo="grid0"  width="778" height="200" autoFill="false"  >
		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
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
		  <odin:gridColumn  header="与申请家庭关系"  dataIndex="hkc023" codeType="HKC023" editor="select" edited="false" required="true" width="80"/>
		  <odin:gridColumn  header="与户主关系"  dataIndex="aae144" codeType="AAE144" editor="select" edited="false" required="true" width="80"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" editor="text"  edited="false" width="100"/>
		  <odin:gridColumn  header="身份证" dataIndex="aae135" editor="text"  edited="false" width="100"/>
		  <odin:gridColumn  header="年龄" dataIndex="age"  editor="number" edited="false"  width="90" />
		  <odin:gridColumn  header="出生日期" dataIndex="aac006"  editor="date" edited="false" width="90" />
		  <odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false" codeType="AAC004"  width="90" /> 
		  <odin:gridColumn  header="户口性质" dataIndex="hkc073"  editor="select" edited="false" codeType="HKC073"  width="90" /> 
		  <odin:gridColumn  header="人员类别" dataIndex="hkc026"  editor="select" hidden="true" edited="false" codeType="HKC026"  width="90" />  
		  <odin:gridColumn  header="职业状态" dataIndex="hkc025"  editor="select" edited="false" codeType="HKC025"  width="90" />
		  <odin:gridColumn  header="婚姻状态" dataIndex="hkc027"  editor="select" edited="false" codeType="AAC017"  width="90" />  
		  <odin:gridColumn  header="健康状态" dataIndex="hkc028"  editor="select" edited="false" codeType="HKC028"  width="90" />
		  <odin:gridColumn  header="残疾证号" dataIndex="hkc167"  editor="text" edited="false"  width="90" />
		  <odin:gridColumn  header="残疾类型和等级" dataIndex="hkc168"  editor="select" edited="false" codeType="HKC168"  width="90" />
		  <odin:gridColumn  header="特殊类别" dataIndex="hkc029"  editor="select" edited="false" codeType="HKC029"  width="90" />
		  <odin:gridColumn  header="文化程度" dataIndex="aac011"  editor="select" edited="false" codeType="AAC011"  width="90" />
		  <odin:gridColumn  header="政治面貌" dataIndex="hkc030"  editor="select" edited="false" codeType="HKC030"  width="90" />
		  <odin:gridColumn  header="月收入" dataIndex="hkc031"  editor="number" edited="false"   width="90" />
		  <odin:gridColumn  header="工作单位" dataIndex="aae044"  editor="text" edited="false"   width="90" />
		  <odin:gridColumn  header="特定救助对象" dataIndex="hkc032"  editor="select" hidden="true" edited="false" codeType="HKC032"  width="90" />
		  <odin:gridColumn  header="医保类型" dataIndex="hkc033"  editor="select" edited="false" codeType="HKC033"  width="90" />
		  <odin:gridColumn  header="医保卡号" dataIndex="eac149"  editor="text" edited="false"   width="90" />
		  <odin:gridColumn  header="是否享受医保" dataIndex="hkc034"  editor="select" edited="false" codeType="HKC034"  width="90" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
		        data:[]
		    }
		</odin:gridJsonData>			
		</odin:editgrid>
	
	


		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem1" applyTo="grid1" title="社保信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="386" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="养老金金额"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="失业金金额"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="养老缴费金额"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="失业缴费金额"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="医疗缴费金额"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容6"          dataIndex="hkc206" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容7"          dataIndex="hkc207" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>


		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem2" applyTo="grid2" title="车辆信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="386" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id"   dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="机动车所有人"     dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="身份证明号码"     dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="号牌号码"        dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="号牌种类"         dataIndex="hkc241" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="中文品牌"        dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="车辆识别代码"     dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="发动机号"        dataIndex="hkc206" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="处理时间"        dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="制造厂名称"      dataIndex="hkc231" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="住所详细地址"    dataIndex="hkc240" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>


		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem3" applyTo="grid3" title="房产信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="386" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="hkc210" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="false" edited="false" width="80"/>
		  	  	<odin:gridColumn header="房产证编号"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="房屋坐落地址"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="房屋类型"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="房屋产权类型"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="房屋建筑面积"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="是否居住类房产"          dataIndex="hkc206" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="是否居住类房产"          dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="房屋权利人共有人"          dataIndex="hkc208" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="查询起始时间"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="查询终止时间"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="是否导入"         dataIndex="hkc250" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>


		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem4" applyTo="grid4" title="公积金信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="386" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="公积金账号"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="工资基数"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="缴交额"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="缴交状态"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="单位公积金帐号"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="单位名称"          dataIndex="hkc206" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="个人余额"          dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="交换时间"          dataIndex="hkc208" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>


		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem5" applyTo="grid5" title="工商信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="386" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="企业注册号"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="企业名称"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="法定代表人（负责人）"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="行业类型"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="注册资本"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="成立日期"          dataIndex="hkc206" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="登记机关"          dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="法人证件类型"          dataIndex="hkc208" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="法人证件号码"          dataIndex="hkc209" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="交换时间"         dataIndex="hkc210" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="企业地址"         dataIndex="hkc231" hidden="false" edited="false" width="300"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="经营范围"         dataIndex="hkc240" hidden="false" edited="false" width="1400"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容50"         dataIndex="hkc250" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>



		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc602" codeType="HKC602"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem6" applyTo="grid6" title="银行信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="386" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc602"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="aae217" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="协查结果"        dataIndex="hkc602" hidden="false" edited="false" width="80" codeType="HKC602" editor="select"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="true" edited="false" width="80"/>
		  	  	<odin:gridColumn header="内容1"          dataIndex="hkc201" hidden="true" edited="false" width="80"/>  
				<odin:gridColumn header="内容2"          dataIndex="hkc202" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容3"          dataIndex="hkc203" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容4"          dataIndex="hkc204" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容5"          dataIndex="hkc205" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容6"          dataIndex="hkc206" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容7"          dataIndex="hkc207" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容8"          dataIndex="hkc208" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容9"          dataIndex="hkc209" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容10"         dataIndex="hkc210" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容11"         dataIndex="hkc211" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容12"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容13"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="数据来源"         dataIndex="hkc250" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>
		
		
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
		<odin:gridWithPagingTool property="gridItem7" applyTo="grid7" title="地税信息" sm="cell" topToolBar="false" url="/common/pageQueryAction.do?method=query" width="772" height="200" autoFill="false" >
		<odin:gridJsonDataModel>
				<odin:gridDataCol name="aae100"/>
				<odin:gridDataCol name="aae217"/>
				<odin:gridDataCol name="hkc198"/>
				<odin:gridDataCol name="hkc199"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="hkc330"/>
				<odin:gridDataCol name="aac001"/>
			  	<odin:gridDataCol name="hkc201"/>
				<odin:gridDataCol name="hkc202"/>
				<odin:gridDataCol name="hkc203"/>
				<odin:gridDataCol name="hkc204"/>
				<odin:gridDataCol name="hkc205"/>
				<odin:gridDataCol name="hkc206"/>
				<odin:gridDataCol name="hkc207"/>
				<odin:gridDataCol name="hkc208"/>
				<odin:gridDataCol name="hkc209"/>
				<odin:gridDataCol name="hkc210"/>
				<odin:gridDataCol name="hkc211"/>
				<odin:gridDataCol name="hkc212"/>
				<odin:gridDataCol name="hkc213"/>
				<odin:gridDataCol name="hkc214"/>
				<odin:gridDataCol name="hkc215"/>
				<odin:gridDataCol name="hkc216"/>
				<odin:gridDataCol name="hkc217"/>
				<odin:gridDataCol name="hkc218"/>
				<odin:gridDataCol name="hkc219"/>
				<odin:gridDataCol name="hkc220"/>
				<odin:gridDataCol name="hkc221"/>
				<odin:gridDataCol name="hkc222"/>
				<odin:gridDataCol name="hkc223"/>
				<odin:gridDataCol name="hkc224"/>
				<odin:gridDataCol name="hkc225"/>
				<odin:gridDataCol name="hkc226"/>
				<odin:gridDataCol name="hkc227"/>
				<odin:gridDataCol name="hkc228"/>
				<odin:gridDataCol name="hkc229"/>
				<odin:gridDataCol name="hkc230"/>
				<odin:gridDataCol name="hkc231"/>
				<odin:gridDataCol name="hkc232"/>
				<odin:gridDataCol name="hkc233"/>
				<odin:gridDataCol name="hkc234"/>
				<odin:gridDataCol name="hkc235"/>
				<odin:gridDataCol name="hkc236"/>
				<odin:gridDataCol name="hkc237"/>
				<odin:gridDataCol name="hkc238"/>
				<odin:gridDataCol name="hkc239"/>
				<odin:gridDataCol name="hkc240"/>
				<odin:gridDataCol name="hkc241"/>
				<odin:gridDataCol name="hkc242"/>
				<odin:gridDataCol name="hkc243"/>
				<odin:gridDataCol name="hkc244"/>
				<odin:gridDataCol name="hkc245"/>
				<odin:gridDataCol name="hkc246"/>
				<odin:gridDataCol name="hkc247"/>
				<odin:gridDataCol name="hkc248"/>
				<odin:gridDataCol name="hkc249"/>
				<odin:gridDataCol name="hkc250"/>
				<odin:gridDataCol name="prseno" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  	  <odin:gridRowNumColumn />
				<odin:gridColumn header="有效标志"       dataIndex="aae100" hidden="true" edited="false" width="80" codeType="AAE100" editor="select"/>
				<odin:gridColumn header="获取时间"       dataIndex="hkc213" hidden="false" edited="false" width="135"/>
				<odin:gridColumn header="流水号"         dataIndex="hkc198" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="接口类型"       dataIndex="hkc199" hidden="true" edited="false" width="80" codeType="HKC199" editor="select"/>
				<odin:gridColumn header="姓名"           dataIndex="aac003" hidden="false" edited="false" width="60"/>
				<odin:gridColumn header="身份证"         dataIndex="aae135" hidden="false" edited="false" width="137"/>
				<odin:gridColumn header="接口信息明细id" dataIndex="hkc330" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="人员id"         dataIndex="aac001" hidden="false" edited="false" width="80"/>
		  	  	<odin:gridColumn header="纳税人姓名"          dataIndex="hkc201" hidden="false" edited="false" width="80"/>  
				<odin:gridColumn header="纳税人企业名称"          dataIndex="hkc202" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="征税税务机构名称"          dataIndex="hkc203" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="纳税人企业注册地址"          dataIndex="hkc204" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="纳税人企业经营地址"          dataIndex="hkc205" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="纳税人企业联系电话"          dataIndex="hkc206" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="收入年月"          dataIndex="hkc207" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="税种"          dataIndex="hkc208" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="税目"          dataIndex="hkc209" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="收入"         dataIndex="hkc210" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="税额"         dataIndex="hkc211" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="查询起始时间"         dataIndex="hkc212" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="查询终止时间"         dataIndex="hkc213" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容14"         dataIndex="hkc214" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容15"         dataIndex="hkc215" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容16"         dataIndex="hkc216" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容17"         dataIndex="hkc217" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容18"         dataIndex="hkc218" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容19"         dataIndex="hkc219" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容20"         dataIndex="hkc220" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容21"         dataIndex="hkc221" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容22"         dataIndex="hkc222" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容23"         dataIndex="hkc223" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容24"         dataIndex="hkc224" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容25"         dataIndex="hkc225" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容26"         dataIndex="hkc226" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容27"         dataIndex="hkc227" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容28"         dataIndex="hkc228" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容29"         dataIndex="hkc229" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容30"         dataIndex="hkc230" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容31"         dataIndex="hkc231" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容32"         dataIndex="hkc232" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容33"         dataIndex="hkc233" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容34"         dataIndex="hkc234" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容35"         dataIndex="hkc235" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容36"         dataIndex="hkc236" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容37"         dataIndex="hkc237" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容38"         dataIndex="hkc238" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容39"         dataIndex="hkc239" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容40"         dataIndex="hkc240" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容41"         dataIndex="hkc241" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容42"         dataIndex="hkc242" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容43"         dataIndex="hkc243" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容44"         dataIndex="hkc244" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容45"         dataIndex="hkc245" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容46"         dataIndex="hkc246" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容47"         dataIndex="hkc247" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容48"         dataIndex="hkc248" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="内容49"         dataIndex="hkc249" hidden="true" edited="false" width="80"/>
				<odin:gridColumn header="是否导入"         dataIndex="hkc250" hidden="false" edited="false" width="80"/>
				<odin:gridColumn header="prseno"       dataIndex="prseno" hidden="true" edited="false" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
		</odin:gridWithPagingTool>


</odin:tabCont >

<odin:tabCont itemIndex="tab2" className="">
      <table>
      <tr><td><iframe frameborder='0' id="iframe" width='787' height='1400'></iframe></td></tr>
      </table>
</odin:tabCont>
<odin:tabCont itemIndex="tab3" className="">
      <table>
      <tr><td><iframe frameborder='0' id="iframe2" width='787' height='1400'></iframe></td></tr>
      </table>
</odin:tabCont>
</odin:tab>




<tr>
	<td>
	   <odin:groupBox title="民主评议意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr>
					<odin:select property="hkc173" label="与申报情况" editor="false" codeType="HKC173" value="1" required="true" disabled="true"/>
					<odin:select property="hkc174" label="民主评议" editor="false" codeType="HKC174" value="2" required="true" disabled="true"/>
					
				</tr>
				<tr>
					<odin:textEdit property="hkc170" label="记录人员" required="true" disabled="true"/>
					<odin:dateEdit property="hkc171" label="评议时间" required="true" disabled="true"/>
				</tr>
				<tr>
					<odin:textarea property="hkc175" disabled="true" colspan="4" rows="2" cols="102" maxlength="500" label="参加评议人员&nbsp;<br/>(用逗号分隔人员)" required="true"/>
				</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="村/社区核查意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:dateEdit property="hkc185" label="公式开始时间" required="true" disabled="true"></odin:dateEdit>
					<odin:dateEdit property="hkc075" label="公示结束时间" required="true" disabled="true"></odin:dateEdit>
					<td>
					</td>
					<td>
					</td>
					<odin:hidden property="hkc076"/>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052" label="社区居委会&nbsp;&nbsp;<br/>(村民委员会)&nbsp;&nbsp;<br/>核查意见&nbsp;&nbsp;" colspan="6"  rows="4" required="true" disabled="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc078" label="经办人" required="true" disabled="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079" label="经办日期" required="true" disabled="true"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="镇/街道复核意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		 	  	<tr>
		   		<odin:numberEdit property="hkc189" maxlength="10" decimalPrecision="2" label="建议救助金额" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052_z" label="镇人民政府&nbsp;&nbsp;<br/>(街道办事处)&nbsp;&nbsp;<br/>复核意见&nbsp;&nbsp;" colspan="6"  rows="4" required="true" disabled="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc078_z" label="经办人" required="true" disabled="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079_z" label="经办日期" required="true" disabled="true"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="区审批意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   		    <odin:textarea property="hkc052_q" label="区民政局&nbsp;&nbsp;<br/>审核意见&nbsp;&nbsp;" colspan="6"  required="true" rows="4" ></odin:textarea>
		   		</tr>
		   		<tr>
		   		    <odin:select property="hkc053" codeType="HKC053" label="审核结果"  required="true"></odin:select>
		   			<odin:textEdit property="hkc078_q" label="经办人" required="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079_q" label="经办日期" required="true"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>


</odin:form>
<script>
	Ext.onReady(
		function(){
			MDParam = window.dialogArguments;
			document.all.hkc001.value=<%=hkc001%>;
			document.all.aac001.value=<%=aac001%>;
			query(<%=hkc001%>);
		}
	);
</script>
</odin:base>
</body>
</html>

