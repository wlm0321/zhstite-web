<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员操作日志查询</title>
<odin:head/>
<script type="text/javascript" src="AllAroundQuery.js"></script>
<script type="text/javascript" src="takePersonStub.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>
<script type="text/javascript" src="calcStub.js"></script>
<script type="text/javascript" src="checkFamilyInfoStub.js"></script>
<% String hkc001=request.getParameter("hkc001"); %>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="申请人信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	    <tr>
		   	    	<odin:textEdit property="aac003" label="申请人姓名" readonly="true"></odin:textEdit>
		   	    	<odin:textEdit property="aae135" label="申请人身份证" readonly="true"></odin:textEdit>
		   	    	<odin:dateEdit property="aac006" label="出生年月" readonly="true"></odin:dateEdit>
		   	    </tr>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:hidden property="aac004"/>
				    <odin:hidden property="hkc001"/>
				    
					<odin:select property="aab301" label="所属区"  readonly="true" codeType="AAB301"   filter=" aaa102 in('330402','330403','330411') " editor="false" ></odin:select>
					<odin:select property="eab009" label="镇/街道" readonly="true" codeType="EAB009"   editor="false" filter=" aaa102 not in('102','104','106','107','203') " ></odin:select>
					<odin:select property="eab030" label="村/社区" readonly="true" codeType="EAB030" editor="false"  ></odin:select>
					
		   		</tr>
		   		<tr>
		   		 	<odin:select property="hkc009" label="申请类别" readonly="true"   editor="false" codeType="HKC009" ></odin:select>
		   			<odin:select property="hkc010" label="家庭类别" readonly="true" editor="false"   codeType="HKC010"></odin:select>
		   			<odin:select property="hkc012" label="低保类型" readonly="true" editor="false"   codeType="HKC012"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc070" label="户主姓名" readonly="true"  ></odin:textEdit>
		   			<odin:textEdit property="hkc071" label="户主身份证" readonly="true"  ></odin:textEdit>
		   			<odin:select property="hkc013" label="家庭户口" readonly="true" editor="false"   codeType="HKC013" ></odin:select>
		   			
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc188" label="低保证号" maxlength="50" readonly="true"  ></odin:textEdit>
		   			<odin:select property="hkc015" label="困难类型" editor="false" readonly="true"    codeType="HKC015"></odin:select>
		   			<odin:select property="hkc016" label="住房性质" editor="false" readonly="true"    codeType="HKC016"></odin:select>
		   			
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="aae006" label="家庭住址"  readonly="true"   colspan="4" width="415"/>
		   		    <odin:textEdit property="hkc165" label="联系电话" readonly="true"  />
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc018" label="住房总面积" readonly="true"  decimalPrecision="2" maxlength="8"    onchange="changeHkc018()"></odin:numberEdit>
		   			<odin:numberEdit property="hkc019" label="人均使用面积" readonly="true"  decimalPrecision="2" maxlength="8" value="0.00"   ></odin:numberEdit>
		   			<odin:textEdit property="hkc166" label="邮政编码" readonly="true"  />
		   		</tr>
		   		<tr>
		   			<odin:select property="hkc017" label="住房结构"  readonly="true"  editor="false"  codeType="HKC017"></odin:select>
		   			<odin:select property="hkc187" label="是否集中供养" readonly="true"  editor="false" codeType="HKC187" value="0"></odin:select>
		   			<odin:numberEdit property="hkc014" label="家庭总人口" readonly="true"  decimalPrecision="0" maxlength="2" readonly="true" onchange="changeHkc018()"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <td ><div style="FONT-SIZE: 12px"> 帮扶意愿：</div></td>
		   		    <td colspan="5">
		   		       <table>
		   		       		<tr>
		   		       		    <odin:hidden property="hkc020"/>
		   		       			<td><odin:checkbox property="hkc020_1" label="助医   "  ></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_2" label="助学   "  ></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_3" label="助房   "  ></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_4" label="助困   " ></odin:checkbox></td>
					   		 	<td><odin:checkbox property="hkc020_5" label="结对帮 "  ></odin:checkbox></td>
		   		       		</tr>
		   		       </table>
		   		    </td>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc021" colspan="6" maxlength="500"   label="致贫原因" rows="4" readonly="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   			<odin:textarea property="hkc022" colspan="6" maxlength="500"  label="家庭备注" rows="4" readonly="true"></odin:textarea>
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
				<odin:select property="aae008" label="发放银行" editor="false" codeType="AAE008"   readonly="true"></odin:select>
				<odin:textEdit property="aae010" label="银行账号"   readonly="true"></odin:textEdit>
			</tr>	
			<tr>
				<odin:textEdit property="hkc200" label="银行卡开户人姓名" readonly="true" ></odin:textEdit>
				<odin:textEdit property="hkc301" label="银行卡开户人身份证" readonly="true"></odin:textEdit>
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
					<odin:numberEdit property="hkc038" label="粮 食 类" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc039" label="蔬 菜 类" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc040" label="林 果 类" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc044" label="养猪、禽类" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc042" label="水产养殖类" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc046" label="其他养殖业" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc186" label="赡养/抚养/扶养收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   			<odin:numberEdit property="hkc041" label="其它类收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   			<odin:numberEdit property="hkc043" label="劳动力固定性收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc045" label="劳动力临时收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc047" label="经营性收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
					<odin:numberEdit property="hkc048" label="财产性收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc049" label="转移性收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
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
					<odin:numberEdit property="hkc144" label="直接现金收入" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:hidden property="hkc145"/>
					<odin:hidden property="hkc146"/>
					<odin:numberEdit property="hkc154" label="银行储蓄" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc155" label="其它金融性财产" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    
		   		    <odin:textEdit property="hkc156" label="户口簿号"  readonly="true"/>
		   		    <odin:textEdit property="hkc157" label="户房（地）产证号"  readonly="true"/>
		   			<odin:textEdit property="hkc158" label="住房租赁证号"  readonly="true"/>
		   		</tr>
		   		<tr>
		   			
		   			<odin:textEdit property="hkc159" label="租赁合同证明号"  readonly="true"/>
		   			<odin:textEdit property="hkc161" label="耕地面积"  readonly="true"/>
		   			<odin:textEdit property="hkc162" label="山林面积"  readonly="true"/>
		   		</tr>
		   		<tr>
		   			<odin:textEdit property="hkc163" label="水塘面积"  readonly="true"/>
		   			<odin:textEdit property="hkc164" label="其它面积" readonly="true" />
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
					<odin:select property="hkc090" label="收入累计月份" data="['6','6个月'],['12','12个月']" value="12" editor="false"  readonly="true"></odin:select>
					<odin:hidden property="hkc091"/>
					<odin:hidden property="hkc092"/>
					<odin:numberEdit property="hkc093" label="家庭合计收入" value="0"   readonly="true" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
					<odin:numberEdit property="hkc094" label="年人均纯收入" value="0"   readonly="true" decimalPrecision="2" maxlength="10" ></odin:numberEdit>
		   		</tr>
		   		<tr>
		   		    <odin:numberEdit property="hkc095" label="月人均收入" value="0"    decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc176" label="待遇享受人数" value="0"    readonly="true"></odin:numberEdit>
		   		    <odin:numberEdit property="hkc179" label="其中孤儿数" value="0" readonly="true" ></odin:numberEdit>
		   		    <odin:hidden property="hkc179_c" value="0"/>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
			   	    	<table id="div_table" style="display:none;">			   	 	
				   	 	
						 <tr>
				 		<odin:numberEdit property="hkc180" value="0" label="&nbsp;&nbsp;&nbsp;城镇人数" readonly="true"/>
				 		<odin:numberEdit property="hkc181" value="0" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村人数" size="26" readonly="true"/>
				 		<td></td>
				 		<td></td>
					 </tr>
			   	 	 </table>
			   	 	 </td>
		   		</tr>
		   		<tr>
		   		    <odin:hidden property="hkc097_c" value="0"/>
		   			<odin:numberEdit property="hkc097" label="重度残疾人数" decimalPrecision="2" maxlength="10"  value="0" readonly="true"></odin:numberEdit>
		   			<odin:numberEdit property="hkc096" label="家庭应享受月救济金" decimalPrecision="2" maxlength="10" readonly="true"></odin:numberEdit>
					<odin:numberEdit property="hkc098" label="低保标准" decimalPrecision="2" maxlength="10" readonly="true" ></odin:numberEdit>
		   		</tr>
		   		<tr>
			   		<td colspan="6">
				   	    <table id="div_table2" style="display:none;">			   	 	 	
						<tr>
					 		<odin:numberEdit property="hkc182" label="城镇低保标准" readonly="true"/>
					 		<odin:numberEdit property="hkc183" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;农村低保标准" size="26" readonly="true"/>
					 		<td></td>
					 		<td></td>
						 </tr>
				   	 	</table>
				    </td>
			   </tr>
			   <tr>
			   		<odin:numberEdit property="hkc077" label="发放金额" readonly="true"  ></odin:numberEdit>
			   </tr>
			   <tr id="zcxpk" style="display:none;">
		   			<odin:numberEdit property="hkc505" label="月人均支出" readonly="true" ></odin:numberEdit>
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
	<odin:editgrid  property="gridItem" topBarId="myToolBar1" applyTo="grid1" title="家庭成员信息"  width="765" height="200" autoFill="false" >
		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
		  <odin:gridDataCol name="hkc999"/>
		  <odin:gridDataCol name="hkc305"/>
		  <odin:gridDataCol name="hkc306"/>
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
		  <odin:gridColumn  header="户主"  dataIndex="hkc999"  editor="checkbox" edited="false"  width="60"/>
		  <odin:gridColumn  header="是否注销"  dataIndex="hkc305"  editor="checkbox" edited="false"  width="80"/>
		  <odin:gridColumn  header="注销日期" dataIndex="hkc306"  editor="date" format="Ymd" edited="false" width="90" />
		  <odin:gridColumn  header="与申请家庭关系"  dataIndex="hkc023" codeType="HKC023" editor="select" edited="false"   width="80"/>
		  <odin:gridColumn  header="与户主关系"  dataIndex="aae144" codeType="AAE144" editor="select" edited="false"   width="80"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" editor="text"  edited="false" width="100"/>
		  <odin:gridColumn  header="身份证" dataIndex="aae135" editor="text"  edited="false" width="100"/>
		  <odin:gridColumn  header="年龄" dataIndex="age"  editor="number" edited="false"  width="90" />
		  <odin:gridColumn  header="出生日期" dataIndex="aac006"  editor="date" edited="false" width="90" />
		  <odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false" codeType="AAC004"  width="90" /> 
		  <odin:gridColumn  header="户口性质" dataIndex="hkc073"  editor="select" edited="false" codeType="HKC073"  width="90" /> 
		  <odin:gridColumn  header="人员类别" dataIndex="hkc026"  editor="select" hidden="false" edited="true" codeType="HKC026"  width="90" />  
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
		  <odin:gridColumn  header="特定救助对象" dataIndex="hkc032"  editor="select" hidden="false" edited="true" codeType="HKC032"  width="90" />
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
</table>
</odin:base>
<script>
	Ext.onReady(function(){
		takeFamilyInfo(<%=hkc001%>);
	});
</script>
</body>
</html>


