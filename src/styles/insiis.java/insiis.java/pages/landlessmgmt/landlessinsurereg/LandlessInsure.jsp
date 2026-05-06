<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/auditing/seleStub.js"></script>
<script type="text/javascript" src="checkTXBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="getUnitsStub.js"></script>
<script type="text/javascript" src="getPersonJbInfoStub.js"></script>
<script type="text/javascript" src="checkAc43Aae140Stub.js"></script>
<script type="text/javascript" src="checkaaz001_bzdStub.js"></script>
<script type="text/javascript" src="LandlessInsure.js"></script>
<script type="text/javascript" src="checkTreadeRepeadStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/landlessmgmt/landlessinsurereg/SaveAction.do?method=save" method="post">
<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02'))"    value="01"
	     onchange="filterAae160" />  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false"   />
		 </tr>
	   <tr>
	   	<odin:dateEdit property="aae035_str" label="变更日期" format="Ym"  readonly="false" onchange="checkaae035()" />
	   	<odin:dateEdit property="systimes" label="操作日期" format="Y-m-d"  readonly="true"/>
	   </tr>			     		   
	</table>
</odin:groupBox>
<odin:groupBox title="所属行政区域信息">
			<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			   <tr>
			   	 <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" onchange="getEab009()"/>
				 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  onchange="getEab030()"/>
				 <odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false" />
				 <odin:hidden property="aac003" />
				 <odin:hidden property="aac001" />
				<odin:hidden property="eac001" />
				<odin:hidden property="aab001_1" />
				<odin:hidden property="eab001_1" />
				<odin:hidden property="aae035" />
				<odin:hidden property="aac054" />
				<odin:hidden property="aaa121"/> <!--  业务日志-->
					<odin:hidden property="aaz001_1"/>
			   </tr>
		 </table>
</odin:groupBox>	

<odin:groupBox  property="mygroupBox1" title="业务信息" >
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:dateEdit property="eaa082" format="Ym"  label="被征地开始年月" onchange="checkeaa082()"/>
								<odin:dateEdit property="eaa083" format="Ym"  label="被征地结束年月" onchange="checkeaa083()"/>   
								<odin:select property="aac012" label="个人身份"  editor="false"  codeType="AAC012" value="90" readonly="true" />
							
		   	 	 			</tr>
		   	 	 			<tr>
	       						<odin:select property="eac066" label="参保身份" codeType="EAC066"  editor="false" value="60" readonly="true"/>
	       						<odin:select property="eac200"  label="二分二换标识" codeType="EAC200" editor="true"  value="0"  />
		   						<odin:select property="eac147" label="征地人员标识" codeType="EAC147" editor="false"  value="1" readonly="true"/>
	       							
		   					
		   					</tr>	
		   					<tr>
		   						<odin:select property="eac070" label="人员状态"   value="0" data="['0','未到龄'],['2','到龄']"  readonly="false" onchange="changeEac070"/>
		   						 <td colspan="2"><div id="flag2" style="display: none;"><input type="checkbox" name="blacklistFlag" checked='checked' /><font size="2">新参保等待期设置(勾中：是，不勾：否)</font></div></td>	 
		   					</tr>  		 
	</table>
</odin:groupBox>

<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
				</table>
				<table>
					 <tr valign="top">
			            <td>
			               <div id="div_ab02"></div>
			            </td>
					</tr> 
				</table>
</odin:groupBox>

<odin:groupBox title="导盘" >
				<table  border="0" id="yw3" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
</odin:groupBox>
  <div id="div_ac01"></div>
<odin:groupBoxNew contentEl="div_ac01" property="list2" collapsible="false"></odin:groupBoxNew>
<div id="div_ac02"></div>
<odin:groupBoxNew contentEl="div_ac02" property="list3" collapsible="false"></odin:groupBoxNew>
     




<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list1" applyTo="div_ab02"  width="770" height="220"  autoFill="false"   title="" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check" type="boolean"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aae180_upper" />
	  <odin:gridDataCol name="aae180_lower" />
	  <odin:gridDataCol name="aaz289" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="选择" gridName="list1"  width="60" dataIndex="check" edited="false" checkBoxClick="checkBoxClick" editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="120" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/> 
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" hidden="true"codeType="EAC086" edited="true"/>
 	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="120" editor="select" codeType="AAB033" edited="false"/>
	  <odin:gridColumn   header="特殊标志" width="90" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="征缴费率" width="320" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
	  <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true" hidden="true"/>
 	  <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  hidden="true" isLast="true"/>
	</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar2">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	
<odin:editgrid property="list2" applyTo="div_ac01" topBarId="myToolBar2" title="在职列表" width="770" height="350" autoFill="false" sm="row">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" type="boolean"/>
  <odin:gridDataCol name="num" />
    <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />  
  <odin:gridDataCol name="aac005"/>
  <odin:gridDataCol name="aab301"/>
  <odin:gridDataCol name="eab009"/>
  <odin:gridDataCol name="eab030"/>
  <odin:gridDataCol name="aac009"/>
  <odin:gridDataCol name="eac101"/>
  <odin:gridDataCol name="aac013"/>
  <odin:gridDataCol name="aae006"/> 
  <odin:gridDataCol name="aac007"/>
  <odin:gridDataCol name="eaa082"/>
  <odin:gridDataCol name="eaa083"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="list2"  dataIndex="check" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="人员Id"  dataIndex="aac001" hidden="true" width="80"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="开始年月" dataIndex="eaa082" width="100"/>
  <odin:gridColumn  header="结束年月" dataIndex="eaa083" width="100"/>
  <odin:gridColumn  header="区" dataIndex="aab301" width="100" editor="select" codeType="AAB301" edited="false"/> 
  <odin:gridColumn  header="所属镇/街道" dataIndex="eab009" width="100" editor="select" codeType="EAB009" edited="false"/> 
  <odin:gridColumn  header="所属社区/村" dataIndex="eab030" width="100" editor="select" codeType="EAB030" edited="false"/>  
  <odin:gridColumn  header="户籍" dataIndex="aac009" width="50" editor="select" codeType="AAC009" edited="false"/> 
  <odin:gridColumn  header="联系方式" dataIndex="eac101" width="100"/> 
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>


			<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
			<odin:editgrid property="list3" applyTo="div_ac02" topBarId="myToolBar1" title="退休列表"  width="780"  height="370" autoFill="false" sm="row">
				<odin:gridJsonDataModel>
					<odin:gridDataCol name="check" type="boolean"/>
  					<odin:gridDataCol name="num" />
					<odin:gridDataCol name="aac003" /> 
					<odin:gridDataCol name="aac001" /> 
					<odin:gridDataCol name="aae135" />   
					<odin:gridDataCol name="aac004" /> 
					<odin:gridDataCol name="aae030" /> 
					<odin:gridDataCol name="aae031" /> 
					<odin:gridDataCol name="eic022" /> 
					<odin:gridDataCol name="eic019" /> 
					<odin:gridDataCol name="eab009" /> 
					<odin:gridDataCol name="aae006" /> 
					<odin:gridDataCol name="aae007" /> 
					<odin:gridDataCol name="aae005" /> 
					<odin:gridDataCol name="aab001" /> 
					<odin:gridDataCol name="jfje" /> 
					<odin:gridDataCol name="jfsj" /> 
					<odin:gridDataCol name="aic162" /> 
					<odin:gridDataCol name="eae007" /> 
					<odin:gridDataCol name="ffje" /> 
					<odin:gridDataCol name="eac062" /> 
					<odin:gridDataCol name="eac063" /> 
					<!--					<odin:gridDataCol name="eac069" />   -->

					<odin:gridDataCol name="aae008" /> 
					<odin:gridDataCol name="aae010" /> 
							<odin:gridDataCol name="aac002" /> 
					<odin:gridDataCol name="errorMessage" isLast="true"/> 
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridRowNumColumn/>
					 <odin:gridColumn  header="selectall" gridName="list3"  dataIndex="check" width="50" editor="checkbox" edited="true"/>
 					 <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
 					    <odin:gridColumn  header="人员Id"  dataIndex="aac001" hidden="true" width="80"/>
 					 <odin:gridColumn  header="身份证号"  dataIndex="aae135" width="100"/>
			  		<odin:gridColumn  header="姓名"  dataIndex="aac003"  width="55"/>
			  		<odin:gridColumn  header="性别" dataIndex="aac004" width="55" editor="select" codeType="AAC004" edited="false"/>
			  		<odin:gridColumn  header="开始缴费时间" dataIndex="aae030" width="55"/>
			  		<odin:gridColumn  header="截至缴费时间" dataIndex="aae031" width="55"/>
			  		<odin:gridColumn  header="累计缴费年限" dataIndex="eic022"width="55" />
			  		<odin:gridColumn  header="缴费类型" dataIndex="eic019" width="55"/>
			  		<odin:gridColumn  header="街道" dataIndex="eab009" width="100" editor="select" codeType="EAB009" edited="false"/> 
  					<odin:gridColumn  header="家庭地址" dataIndex="aae006" width="100" edited="false"/>  
			  		<odin:gridColumn  header="邮编" dataIndex="aae007" width="55"/>
			  		<odin:gridColumn  header="电话" dataIndex="aae005"  width="100"/>
			  		<odin:gridColumn  header="单位编号" dataIndex="aab001"  width="100"/>
			  		<odin:gridColumn  header="缴费金额" dataIndex="jfje" width="55"/>
					<odin:gridColumn  header="缴费时间" dataIndex="jfsj" /> 	
			  		<odin:gridColumn  header="退休时间" dataIndex="aic162" width="55"/>
			  		<odin:gridColumn  header="发放金额" dataIndex="ffje" width="55"/>
			  		<odin:gridColumn  header="补发金额" dataIndex="eac063" width="55"/>
			  		<!-- <odin:gridColumn  header="2011土征补贴" dataIndex="eac069" width="55"/> -->
			  		
			  		<odin:gridColumn  header="银行行号" dataIndex="aae008"  width="100"/>
					<odin:gridColumn  header="帐号账号" dataIndex="aae010"  width="100"/>
 					    <odin:gridColumn  header="标记"  dataIndex="aac002" hidden="true" width="60"/>
			  		<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="170" isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
					{
			        	data:[]       
			    	}
				</odin:gridJsonData>		
			</odin:editgrid>
  

<script>
	Ext.onReady(function(){
		 Ext.getCmp('list2').show();
		 Ext.getCmp('list3').hide();
		odin.reSetSelectData('eab009','');
		odin.reSetSelectData('eab030','');
		time();
		odin.setSelectValue("aac050",'01');
		filterAae160();
		document.all.aaa121.value="A20067";
		seteaa082();
	});
</script>
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 

