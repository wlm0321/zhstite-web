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
<script type="text/javascript" src="checkPersonInsuredInStraightpipeunitsStub.js"></script>

<script type="text/javascript" src="checkAc39Ad10Stub.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
<script type="text/javascript" src="checkPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="checkaaz001Stub.js"></script>
<script type="text/javascript" src="insurepay.js"></script>
<script type="text/javascript" src="checkaac001Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/insuresynthesizetowns/SaveInsurePayAction.do?method=saveInsurePay" method="post">

<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>		   			    		   			    		   
			</table>
</odin:groupBox>

<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02','03','04'))"   required="true" 
	     onchange="filterAae160" />  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false" value="" required="true" />
	  	<odin:hidden property="aaa121"/> <!--  业务日志-->
	  			 <odin:hidden property="aac001" />
	  			 <odin:hidden property="aae135" />
	  			 <odin:hidden property="eac001" />
	  			 <odin:hidden property="aac003" />
	  			  <odin:hidden property="flag1" /><!-- 有参加过养老 １-->
	  			   <odin:hidden property="flag2" /><!-- 有参加过医保　１ -->
	  			   <odin:hidden property="flag3" /><!-- 有缴过养老双缴双保　１ -->
	  			   <odin:hidden property="flag4" /><!-- 有缴过医保双缴双保　１-->
	  			     <odin:hidden property="flag5" />
	  			       <odin:hidden property="flag6" />
	  			        <odin:hidden property="aab001_" />
	  			         <odin:hidden property="aab004_" />
	   </tr>			     		   
	   <tr>
	   		<odin:dateEdit property="aae035" label="变更年月" format="Ym"  readonly="true" onchange="setTime()" />
	   		<odin:select property="eac145" label="双缴双保标识" codeType="EAC145" editor="false" readonly="false"  value="0"/>
	   		<!-- <td nowrap="nowrap"><odin:checkbox label="不使用导盘" property="checked" onclick="changeFlag()" /></td>  -->
	    
	   </tr>
	   <tr>
			<odin:select property="eac070" label="享受人员类别" codeType="EAC070" editor="false" readonly="false" filter="(aaa102 in('0','1','2','4'))"  value="2"/>		
					
				</tr>
	</table>
</odin:groupBox>	

<div id="div_ab02"></div>
<odin:groupBoxNew contentEl="div_ab02" property="list2grid" collapsible="false"></odin:groupBoxNew>

<odin:groupBoxNew contentEl="sssinfo" property="mygroupBox2" title="人员导入" collapsible="true">
<div id="sssinfo">
<table   border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	 <odin:tabLayOut />
	<tr valign="top"> 
         <td>			
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证> <变更年月>" > 
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
      </tr>    
      <tr valign="top">
	            <td>
	               <div id="div_ac01"></div>
	            </td>
	  </tr>    
</table>
</div>
</odin:groupBoxNew>

	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>	

<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:editgrid property="ac01" topBarId="myToolBar1" applyTo="div_ac01" title="" width="770" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" /> 
  <odin:gridDataCol name="aac001" />  
  <odin:gridDataCol name="aae035" />  
  <odin:gridDataCol name="ylcb" /> 
  <odin:gridDataCol name="ybcb" /> 
  <odin:gridDataCol name="yljf" />
  <odin:gridDataCol name="ybjf" />  
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="变更年月" dataIndex="aae035" width="80"/> 
  <odin:gridColumn  header="人员ID" dataIndex="aac001" width="150" hidden="true"/>
  <odin:gridColumn  header="养老参保" dataIndex="ylcb" width="150" hidden="true"/>
  <odin:gridColumn  header="医保参保" dataIndex="ybcb" width="150" hidden="true"/>
  <odin:gridColumn  header="养老缴费" dataIndex="yljf" width="150" hidden="true"/>
  <odin:gridColumn  header="医保缴费" dataIndex="ybjf" width="150" hidden="true"/>  
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list" applyTo="div_ab02"  width="770" height="220"  autoFill="false"   title="" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aae180_upper" /> 
	    <odin:gridDataCol name="aae180_lower" /> 	
	  <odin:gridDataCol name="aaz289" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list"   width="30" dataIndex="check"  editor="checkbox" edited="true" checkBoxClick="checkBoxClick" checkBoxSelectAllClick="allcheckBoxClick"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="120" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" codeType="EAC086" edited="false"/>
	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="120" editor="select" codeType="AAB033" edited="false"/>
	  <odin:gridColumn   header="特殊标志" width="90" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="false"

  hidden="true"/>
 <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="false" 

  hidden="true"/>
	  <odin:gridColumn   header="征缴费率" width="320" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" isLast="true"/> 
	</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>


</odin:form>
<script>
	Ext.onReady(function(){
		document.all.flag1.value="0";
		document.all.flag2.value="0";
		document.all.flag3.value="0";
		document.all.flag4.value="0";
		document.all.aaa121.value="A20116";
		time();
		odin.setSelectValue("aac050",'01');
		filterAae160();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

