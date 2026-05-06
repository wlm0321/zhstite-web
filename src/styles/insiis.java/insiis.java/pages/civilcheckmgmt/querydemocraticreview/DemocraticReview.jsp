<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>核对录入</title>
<odin:head/>
<script type="text/javascript" src="DemocraticReview.js"></script>
<script type="text/javascript" src="../checkapply/check.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<odin:MDParam></odin:MDParam>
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

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/querydemocraticreview/SaveAction.do?method=save" method="post">
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="申请人信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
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
					<odin:select property="aab301" label="区"   codeType="AAB301" filter=" aaa102 in('330402','330403','330411') "  required="true" editor="false" onchange="getEab009"></odin:select>
					<odin:select property="eab009" label="镇/街道"   codeType="EAB009" filter=" aaa102 not in('102','104','106','107','203') " required="true" editor="false" onchange="getEab030"></odin:select>
					<odin:select property="eab030" label="村/社区"   codeType="EAB030" required="true" editor="false"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc142" label="核对类别" required="true"   codeType="HKC142" onchange="onchangehkc142"></odin:select>
		   			<odin:select property="hkc187" label="是否集中供养" disabled="false" codeType="HKC187" ></odin:select>
		   			<odin:select property="hkc017" label="住房结构" editor="false"    codeType="HKC017"></odin:select>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc070" label="户主姓名"   required="true"></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证"   required="true"></odin:textEdit>
		   			<odin:select property="hkc013" label="家庭户口"   editor="false" required="true" codeType="HKC013" onchange="changeHkc013"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc014" label="家庭总人口"   decimalPrecision="0" maxlength="2" readonly="true" onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:select property="hkc015" label="困难类型"   editor="false" required="true" codeType="HKC015"></odin:select>
		   			<odin:select property="hkc016" label="住房性质"   editor="false" required="true" codeType="HKC016"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="aae006" label="家庭住址"   required="true" colspan="4" width="415"/>
		   		    <odin:textEdit property="hkc165" label="联系电话"  />
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc018" label="住房总面积"   decimalPrecision="2" maxlength="8" required="true"  onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:numberEdit property="hkc019" label="人均使用面积"   decimalPrecision="2" maxlength="8" value="0.00" required="true" ></odin:numberEdit>
		   			<odin:numberEdit property="hkc166" label="邮政编码"   maxlength="10" decimalPrecision="0" />
		   		</tr>
		   		<tr>
					<odin:textEdit property="hkc188" label="援助证号" />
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
<div id="civil_payinfo">
	   <odin:groupBox title="支付信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	<tr>
		   		 	<odin:select property="hkc009" label="申请类别" codeType="HKC009" filter="aaa102 in('1','2','3','4','5','6')"></odin:select>
		   			<odin:select property="hkc010" label="家庭类别" codeType="HKC010" onchange="onchangehkc010"></odin:select>
		   			<odin:select property="hkc012" label="低保类型" codeType="HKC012" onchange="onchangehkc010"></odin:select>
		   			
		   	</tr>
		   	<tr>
	   		 	<odin:textEdit property="hkc700" label="水表号"  ></odin:textEdit>
	   			<odin:textEdit property="hkc701" label="水表户主姓名"  ></odin:textEdit>
	   			<odin:textEdit property="hkc702" label="水表户主身份证"  ></odin:textEdit>
		   	</tr>
		   	<tr>
				<odin:textEdit property="hkc200" label="银行卡开户人姓名"></odin:textEdit>	
				<odin:select property="aae008" label="发放银行" editor="false" filter=" aaa102 in('1000','3000','5000','6000','7000')" codeType="AAE008"></odin:select>
				<odin:textEdit property="aae010" label="银行账号"></odin:textEdit>
				
			</tr>
			<tr>
					
				<odin:textEdit property="hkc301" label="银行卡开户人姓名身份证"></odin:textEdit>
			</tr>
		   </table>
		</odin:groupBox>
</div>
</td>
</tr>

<tr>
	<td colspan="6">
		<div id="grid1"></div>
	</td>
</tr>
<tr>
    <td>
    <table>
    <tr>
	<td width="380" align="left" valign="top">
		<div id="grid2"></div>
	</td>			
	<td  align="left" valign="top" >
		<div id="grid3"></div>
	</td>
	</tr>
	</table>
	</td>
</tr>  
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
					<odin:numberEdit property="hkc063" label="存款" decimalPrecision="2"    maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc064" label="股票" decimalPrecision="2"    maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc065" label="基金" decimalPrecision="2"    maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr> 
					<odin:numberEdit property="hkc066" label="债券" decimalPrecision="2"    maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc067" label="其他" decimalPrecision="2"    maxlength="10" ></odin:numberEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="家庭收入信息【收入说明：城镇为半年收入，农村为年收入】" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:hidden property="hkc2Data"/>
					<odin:hidden property="hk11Data"/>
					<odin:hidden property="hk12Data"/>
					<odin:numberEdit property="hkc038" label="粮 食 类"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc039" label="蔬 菜 类"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc040" label="林 果 类"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc044" label="养猪、禽类"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc042" label="水产养殖类"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc046" label="其他养殖业"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc186" label="赡养/抚养/扶养收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   			<odin:numberEdit property="hkc041" label="其它类收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc043" label="劳动力固定性收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc045" label="劳动力临时收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc047" label="经营性收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   		<tr>
					<odin:numberEdit property="hkc048" label="财产性收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
					<odin:numberEdit property="hkc049" label="转移性收入"   decimalPrecision="2" maxlength="10" onchange="calHome()"></odin:numberEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:numberEdit property="hkc144" label="直接现金收入"   decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:hidden property="hkc145"/>
					<odin:hidden property="hkc146"/>
					<odin:numberEdit property="hkc154" label="银行储蓄"   decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc155" label="其它金融性财产"   decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    
		   		    <odin:textEdit property="hkc156" label="户口簿号"   />
		   		    <odin:textEdit property="hkc157" label="户房（地）产证号"   />
		   			<odin:textEdit property="hkc158" label="住房租赁证号"   />
		   		</tr>
		   		<tr>
		   			
		   			<odin:textEdit property="hkc159" label="租赁合同证明号"   />
		   			<odin:textEdit property="hkc161" label="耕地面积"   />
		   			<odin:textEdit property="hkc162" label="山林面积"   />
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc163" label="水塘面积"   />
		   			<odin:textEdit property="hkc164" label="其它面积"   />
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox  >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:select property="hkc090" label="收入累计月份"   data="['6','6个月'],['12','12个月']" value="12" editor="false" onchange="changeHkc013"></odin:select>
					<odin:hidden property="hkc091"/>
					<odin:hidden property="hkc092"/>
					<odin:numberEdit property="hkc093" label="家庭合计收入"   value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:numberEdit property="hkc094" label="年人均纯收入"   value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc095" label="月人均收入"   value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc176" label="待遇享受人数"   value="0" required="true" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc179" label="其中孤儿数"    value="0" readonly="true"></odin:numberEdit>
		   		    <odin:hidden property="hkc179_c" value="0"/>
		   		    <odin:hidden property="hkc184" value="0" />
		   		    <odin:hidden property="hkc184_c" value="0"/>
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
					<odin:numberEdit property="hkc096" label="家庭应享受月救济金" decimalPrecision="2" maxlength="10" disabled="false"></odin:numberEdit>
					<odin:numberEdit property="hkc098" label="低保边缘户标准" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
		   		</tr>
		   		<tr style="display:none; height:30px;" id="yrjzc">
		   			<odin:numberEdit property="hkc505" label="月人均支出"  readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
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
<tr>
	<td>
	   <odin:groupBox title="民主评议意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr>
					<odin:select property="hkc173" label="与申报情况" editor="false" codeType="HKC173" value="1" required="true"  />
					<odin:select property="hkc174" label="民主评议" editor="false" codeType="HKC174" value="2" required="true"  />
					
				</tr>
				<tr>
					<odin:textEdit property="hkc170" label="记录人员" required="true"  />
					<odin:dateEdit property="hkc171" label="评议时间" required="true"  />
				</tr>
				<tr>
					<odin:textarea property="hkc175"   colspan="4" rows="2" cols="102" maxlength="500" label="参加评议人员&nbsp;<br/>(用逗号分隔人员)" required="true"/>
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
					<odin:dateEdit property="hkc185" label="公示开始时间" required="true"  ></odin:dateEdit>
					<odin:dateEdit property="hkc075" label="公示结束时间" required="true"  ></odin:dateEdit>
					<td>
					</td>
					<td>
					</td>
					<odin:hidden property="hkc076"/>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052"   label="社区居委会&nbsp;&nbsp;<br/>(村民委员会)&nbsp;&nbsp;<br/>核查意见&nbsp;&nbsp;" colspan="6"  rows="4" required="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc078"   label="经办人" required="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079"   label="经办日期" required="true"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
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
	<odin:editgrid  property="gridItem" title="家庭成员信息" topBarId="myToolBar1" applyTo="grid1" afteredit="doEdit"  width="765" height="200" autoFill="false"  >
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
	
	<odin:toolBar property="myToolBar2">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="增加" handler="openEmpInfoHouseQuery" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	
<odin:editgrid  property="gridItem2"  topBarId="myToolBar2" applyTo="grid2" title="房产信息"  width="390" height="150" autoFill="false">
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
<odin:editgrid  property="gridItem3" topBarId="myToolBar3" applyTo="grid3"  title="车辆信息"  width="390" height="150" autoFill="false" >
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
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	    MDParam = window.dialogArguments;
		document.all.hkc001.value='<%=request.getParameter("hkc001")%>';
	    var hkc001=document.all.hkc001.value;
	    if(hkc001!="null"&&hkc001!=""){
	         doSelect(hkc001);
			/*odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);*/
	    }else{
	    	alert("不存在人员编码！");
	    }
	});
</script>
</body>
</html>

