<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
	String hkc001 = request.getParameter("hkc001");
	String aaa121 = request.getParameter("aaa121");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民政支出型贫困救助申请信息</title>
<odin:head/>
<script type="text/javascript" src="DistrictInfo.js"></script>
<script type="text/javascript" src="takeInfoStub.js"></script>
<script type="text/javascript" src="takeMedExpensesStub.js"></script>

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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="审核" handler="audit" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>


<odin:form action="/com/insigma/siis/local/module/civilmgmt/spendingtypepoverty/SaveAction.do?method=save" method="post">
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="申请人信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	    <tr>
		   	    	<odin:textEdit property="aac003" label="申请人姓名" disabled="true"></odin:textEdit>
		   	    	<odin:textEdit property="aae135" label="申请人身份证" disabled="true"></odin:textEdit>
		   	    	<odin:dateEdit property="aac006" label="出生年月" disabled="true"></odin:dateEdit>
		   	    </tr>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:hidden property="aac004"/>
				    <odin:hidden property="hkc001"/>
				    <odin:hidden property="aaa121"/>
				    <odin:hidden property="hkc051"/>
				    
					<odin:select property="aab301" label="所属区"  disabled="true" codeType="AAB301" required="true" filter=" aaa102 in('330402','330403','330411') " editor="false"></odin:select>
					<odin:select property="eab009" label="镇/街道" disabled="true" codeType="EAB009" required="true" editor="false" filter=" aaa102 not in('102','104','106','107','203') "></odin:select>
					<odin:select property="eab030" label="村/社区" disabled="true" codeType="EAB030" editor="false" required="true"></odin:select>
					
		   		</tr>
		   		<tr>
		   		 	<odin:select property="hkc009" label="申请类别" disabled="true" required="true" editor="false" codeType="HKC009" filter="aaa102 in('5','6')" onchange="changeHkc009Value"></odin:select>
		   			<odin:select property="hkc010" label="家庭类别" disabled="true" editor="false" required="false" codeType="HKC010"></odin:select>
		   			<odin:select property="hkc012" label="低保类型" disabled="true" editor="false" required="false" codeType="HKC012"></odin:select>
		   			
		   		</tr>
		   		<tr>
<!--		   		 	<odin:select property="hkc009" label="申请类别" required="false" disabled="true" editor="false" codeType="HKC009" filter="aaa102 in('3','4')" onchange="changeHkc009Value"></odin:select>-->
		   			<odin:hidden property="hkc010"/>
		   			<odin:hidden property="hkc012" />
		   			<odin:textEdit property="hkc070" label="户主姓名" required="true" readonly="true"  disabled="true" ></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证" required="true" readonly="true" disabled="true" ></odin:textEdit>
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc013" label="家庭户口" editor="false" required="true" disabled="true"  codeType="HKC013" onchange="changeHkc013"></odin:select>
		   			<odin:textEdit property="aae006" label="家庭住址" required="true" colspan="4" disabled="true"  width="415"/>
		   		    
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc188" label="低收入证号"  maxlength="50" disabled="true" ></odin:textEdit>
		   			<odin:select property="hkc015" label="困难类型" editor="false" required="true" codeType="HKC015" disabled="true" ></odin:select>
		   			<odin:select property="hkc016" label="住房性质" editor="false" required="true" codeType="HKC016" disabled="true" ></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc018" label="住房总面积" decimalPrecision="2" maxlength="8" required="true" disabled="true"   onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:numberEdit property="hkc019" label="人均使用面积" decimalPrecision="2" maxlength="8" value="0.00" disabled="true"  required="true" ></odin:numberEdit>
		   			<odin:textEdit property="hkc166" label="邮政编码" disabled="true"  />
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc165" label="联系电话" disabled="true"  />
		   			<odin:select property="hkc017" label="住房结构" editor="false"  codeType="HKC017" disabled="true" ></odin:select>
		   			<odin:numberEdit property="hkc014" label="家庭总人口" decimalPrecision="0" maxlength="2" readonly="true" disabled="true"  onchange="changeHkc018()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc321" label="用电户号" disabled="true" maxlength="20"/>
		   		</tr>
		   		<tr>
		   		    <td ><div> 帮扶意愿：</div></td>
		   		    <td colspan="5">
		   		       <table>
		   		       		<tr>
		   		       		    <odin:hidden property="hkc020"/>
		   		       			<td><odin:checkbox property="hkc020_1" label="助医   " onclick="checkHKC020()"  disabled="true"></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_2" label="助学   " onclick="checkHKC020()" disabled="true"></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_3" label="助房   " onclick="checkHKC020()" disabled="true"></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_4" label="助困   " onclick="checkHKC020()" disabled="true"></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_5" label="结对帮 " onclick="checkHKC020()" disabled="true"></odin:checkbox></td>
		   		       		</tr>
		   		       </table>
		   		    </td>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc021" colspan="6" maxlength="500" required="true" label="致贫原因" rows="4" disabled="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc022" colspan="6" maxlength="500"  label="家庭备注" rows="4" disabled="true"></odin:textarea>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
<td>
	   <odin:groupBox title="支付信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	<tr>
				<odin:select property="aae008" label="发放银行" editor="false" codeType="AAE008" required="true" disabled="true"></odin:select>
				<odin:textEdit property="aae010" label="银行账号" required="true" disabled="true"></odin:textEdit>
			</tr>	
			<tr>
				<odin:textEdit property="hkc200" label="银行卡开户人姓名" disabled="true"></odin:textEdit>	
				<odin:textEdit property="hkc301" label="银行卡开户人姓名身份证" disabled="true"></odin:textEdit>
			</tr>
			
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
		<div id="grid1"></div>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="家庭收入信息【收入说明：城镇为半年收入，农村为年收入】" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:hidden property="hkc2Data"/>
					<odin:numberEdit property="hkc038" label="粮 食 类" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
					<odin:numberEdit property="hkc039" label="蔬 菜 类" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
					<odin:numberEdit property="hkc040" label="林 果 类" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc044" label="养猪、禽类" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc042" label="水产养殖类" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc046" label="其他养殖业" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc186" label="赡养/抚养/扶养收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   			<odin:numberEdit property="hkc041" label="其它类收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc043" label="劳动力固定性收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
					<odin:numberEdit property="hkc045" label="劳动力临时收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
					<odin:numberEdit property="hkc047" label="经营性收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
					<odin:numberEdit property="hkc048" label="财产性收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
					<odin:numberEdit property="hkc049" label="转移性收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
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
					<odin:numberEdit property="hkc144" label="直接现金收入" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
					<odin:hidden property="hkc145"/>
					<odin:hidden property="hkc146"/>
					<odin:numberEdit property="hkc154" label="银行储蓄" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc155" label="其它金融性财产" decimalPrecision="2" maxlength="10" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    
		   		    <odin:textEdit property="hkc156" label="户口簿号"  disabled="true"/>
		   		    <odin:textEdit property="hkc157" label="户房（地）产证号"  disabled="true"/>
		   			<odin:textEdit property="hkc158" label="住房租赁证号"  disabled="true"/>
		   		</tr>
		   		<tr>
		   			
		   			<odin:textEdit property="hkc159" label="租赁合同证明号"  disabled="true"/>
		   			<odin:textEdit property="hkc161" label="耕地面积"  disabled="true"/>
		   			<odin:textEdit property="hkc162" label="山林面积"  disabled="true"/>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc163" label="水塘面积"  disabled="true"/>
		   			<odin:textEdit property="hkc164" label="其它面积" disabled="true" />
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
					<odin:select property="hkc090" disabled="true" label="收入累计月份" data="['6','6个月'],['12','12个月']" value="12" editor="false" onchange="changeHkc013"></odin:select>
					<odin:hidden property="hkc091"/>
					<odin:hidden property="hkc092"/>
					<odin:numberEdit property="hkc093" label="家庭合计收入"  disabled="true"  value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:numberEdit property="hkc094" label="年人均纯收入" disabled="true"  value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10" size="12"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc095" label="月人均收入"  disabled="true" value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc505" label="月人均支出"  disabled="true" value="0" required="true" readonly="true" decimalPrecision="2" maxlength="10"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc176" label="待遇享受人数" disabled="true"  value="0" required="true" readonly="true"></odin:numberEdit>
		   		    <odin:hidden property="hkc179" value="0"/>
		   		    <odin:hidden property="hkc097" value="0"/>
		   		    <odin:hidden property="hkc179_c" value="0"/>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
			   	    	<table id="div_table" style="display:none;">			   	 	
				   	 	
						 <tr>
				 		<odin:numberEdit property="hkc180" value="0" label="&nbsp;&nbsp;&nbsp;城镇人数" disabled="true" />
				 		<odin:numberEdit property="hkc181" value="0" disabled="true"  label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村人数" size="26"/>
				 		<td></td>
				 		<td></td>
					 </tr>
			   	 	 </table>
			   	 	 </td>
		   		</tr>
		   		<tr>
		   		    
		   			<odin:numberEdit property="hkc503" label="家庭刚性支出总额"  disabled="true"  decimalPrecision="2" maxlength="10" readonly="true" value="0"></odin:numberEdit>
		   			<odin:numberEdit property="hkc096" label="家庭应享受月救济金额" disabled="true"  decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:numberEdit property="hkc098" label="补助标准" disabled="true"  decimalPrecision="2" maxlength="10" readonly="true" size="12"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    
		   			<odin:numberEdit property="hkc502" label="特殊医药费"  disabled="true"  decimalPrecision="2" maxlength="10" readonly="true" value="0"></odin:numberEdit>
		   			<odin:numberEdit property="hkc504" label="就学费用" disabled="true"  decimalPrecision="2" maxlength="10"></odin:numberEdit>
					<odin:numberEdit property="hkc509" label="其他医疗救助金" disabled="true"  decimalPrecision="2" maxlength="10" readonly="true" size="12"></odin:numberEdit>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
				   	    <table id="div_table2" style="display:none;">		
				   	    <tr>
				   	    	<odin:numberEdit property="hkc097_c" label="城镇重度残疾人数" value="0" disabled="true" />
					 		<odin:numberEdit property="hkc097_n" label="&nbsp;&nbsp;&nbsp;&nbsp;农村重度残疾人数" disabled="true"  size="26" value="0"/>
					 		<td></td>
					 		<td></td>
				   	    </tr>	   	 	 	
						<tr>
					 		<odin:numberEdit property="hkc182" label="城镇重度残疾补助标准" disabled="true" />
					 		<odin:numberEdit property="hkc183" label="&nbsp;&nbsp;&nbsp;&nbsp;农村重度残疾补助标准" disabled="true"  size="26"/>
					 		<td>
					 			
					 		
					 		</td>
					 		<td></td>
						 </tr>
				   	 	</table>
				    </td>
			   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>



<tr>
	<td>
	   <odin:groupBox title="费用明细信息" >
	   <table width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut></odin:tabLayOut>
		<tr>
			<odin:dateEdit property="ake010S" label="开始时间"  onkeydown="doTabC(this)" onblur="doTimeC(this)" readonly="true"></odin:dateEdit>
			<odin:dateEdit property="ake010E" label="结束时间"  onkeydown="doTabC(this)" onblur="doAke010C(this)" ></odin:dateEdit>
			<td colspan="2"><odin:button text="查询" handler="chaxun" /></td>
		</tr>
		<tr>
			<td width="356" align="left" valign="top" colspan="6">
				<div style=" width:10px; height:1px;" id="grid6"></div>
			</td>
		</tr>
	</table>
	   
		  
		</odin:groupBox>
	</td>
</tr>

<odin:editgrid property="gridexp" applyTo="grid6"  title="费用明细信息" counting="true" grouping="true" groupCol="aac003" width="779" height="300" autoFill="false" >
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
		<odin:gridDataCol name="aaz216"/>
		<odin:gridDataCol name="aae283"/>
		<odin:gridDataCol name="aaz217"/>
		<odin:gridDataCol name="expcla"/>
		<odin:gridDataCol name="akc194" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  	<odin:gridRowNumColumn />
	    <odin:gridColumn  header="selectall" dataIndex="check" gridName="gridexp" editor="checkbox"  edited="false"/>
		<odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" hidden="true"/>    
		<odin:gridColumn  header="单位ID" dataIndex="aaz001" width="80" hidden="true"/>                                                                                 																																														   
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>                                                                                      																																														
		<odin:gridColumn  header="社保编码" dataIndex="eac001" width="80"/>                                                                              																																														                                                                                                                                           																																														
		<odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>                                                                                   																																														
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100"/>  
		<odin:gridColumn  header="医疗机构" dataIndex="aae044" width="100"/>  																																		                                                                                                                                           																																														
		<odin:gridColumn  header="自负费用" dataIndex="ekb065" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="false"/>   
		<odin:gridColumn  header="自费费用" dataIndex="ekb066" width="80" align="right" decimalPrecision="2" editor="number" countType="sum"  summaryRenderer="screeningSumRender" edited="false" />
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

<tr>
	<td>
	   <odin:groupBox title="村/社区核对意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:dateEdit property="hkc185" label="公示开始时间" disabled="true" required="true" onkeydown="doTab(this)" onblur="doTime(this)" onchange="doTime(this)"></odin:dateEdit>
					<odin:dateEdit property="hkc075" label="公示结束时间" disabled="true" required="true" onkeydown="doTab(this)" onblur="doTime(this)" onchange="doTime(this)"></odin:dateEdit>
					<td></td>
					<td></td>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052" label="社区居委会&nbsp;&nbsp;<br/>(村民委员会)&nbsp;&nbsp;<br/>核查意见&nbsp;&nbsp;" colspan="6"  rows="4" disabled="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc078" label="经办人" disabled="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079" label="经办日期" disabled="true"></odin:dateEdit>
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
		   			<odin:numberEdit property="hkc189" maxlength="10" decimalPrecision="2" label="建议救助金额" required="true" disabled="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052_z" label="镇人民政府&nbsp;&nbsp;<br/>(街道办事处)&nbsp;&nbsp;<br/>审核意见&nbsp;&nbsp;" colspan="6"  rows="4" disabled="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc078_z" label="经办人" disabled="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079_z" label="经办日期" disabled="true"></odin:dateEdit>
		   			<td></td>
		   			<td></td>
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
		   			<odin:dateEdit property="hkc076" label="救济开始时间"  onkeydown="doTab(this)" onblur="doTime(this)" onchange="doTime(this)"></odin:dateEdit>
		   			<odin:numberEdit property="hkc077" label="批准救济金额"  maxlength="10" decimalPrecision="2" readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052_q" label="区民政局&nbsp;&nbsp;<br/>审核意见&nbsp;&nbsp;" colspan="6"  rows="4" ></odin:textarea>
		   		</tr>
		   		<tr>
		   		    <odin:select property="hkc053" codeType="HKC053" label="审核结果" ></odin:select>
		   			<odin:textEdit property="hkc078_q" label="经办人"></odin:textEdit>
		   			<odin:dateEdit property="hkc079_q" label="经办日期" onkeydown="doTab(this)" onblur="doTime(this)" onchange="doTime(this)"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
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
	<odin:editgrid  property="gridItem" applyTo="grid1" title="家庭成员信息"  width="765" height="200" autoFill="false">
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
</table>
</odin:form>
<script>
	Ext.onReady(function(){
		MDParam = window.dialogArguments;
		document.all.aac001.value = '<%=aac001%>';
		document.all.hkc001.value = '<%=hkc001%>';
		document.all.aaa121.value = '<%=aaa121%>';
		document.all.hkc051.value = '<%=aaa121%>';
		
		query(<%=aac001%>);
	});
</script>
</odin:base>
</body>
</html>


