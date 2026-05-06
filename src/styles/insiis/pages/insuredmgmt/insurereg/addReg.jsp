<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>
<script type="text/javascript" src="getInsureInfoStub.js"></script>
<script type="text/javascript" src="getInjuryStub.js"></script>
<script type="text/javascript" src="checkInsureStub.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>
<script type="text/javascript" src="checkac23Stub.js"></script>
<script type="text/javascript" src="findcuttimeStub.js"></script>
<script type="text/javascript" src="setAic020ValueStub.js"></script>
<script type="text/javascript" src="findlasttimeStub.js"></script>
<script type="text/javascript" src="getEaa023Stub.js"></script>
<script type="text/javascript" src="checkaaz001Stub.js"></script>
<script type="text/javascript" src="getUnitsStub.js"></script>
<script type="text/javascript" src="findEac066Stub.js"></script>
<script type="text/javascript" src="getAic020ByAaz001Stub.js"></script>
<script type="text/javascript" src="getPersonRegStub.js"></script>
<script type="text/javascript" src="addReg.js"></script>
<script type="text/javascript" src="checkAae140Stub.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="checkJBInsureStub.js"></script>
<script type="text/javascript" src="ybcbxyStub.js"></script>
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
<odin:form  action="/com/insigma/siis/local/module/insuredmgmt/insurereg/SaveAction.do?method=save" method="post">


<odin:groupBox title="单位查询">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
	    </odin:groupBox>



<odin:groupBox title="变动信息">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	   <tr>
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01','02','03','04','20','21'))"   required="true" 
	     onchange="filterAae160" />  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false" value="" required="true" />
		  <odin:numberEdit  property="aic020"  label="申报缴费基数"   required="true" onchange="aic020check()"/>
		 </tr>
	   <tr>
	   	<odin:dateEdit property="aae035_str" label="变更年月" format="Ym"  readonly="false" maxlength="6" onchange="changeTime()" />
	   	<odin:dateEdit property="systimes" label="操作日期" format="Y-m-d"  disabled="true"/>
	   	<odin:textEdit property="aae013" label="备注" />
	   </tr>
	   <tr>
	    	<odin:dateEdit property="eaa030" label="合同开始时间"  format="Ymd"></odin:dateEdit>
	    	<odin:dateEdit property="eaa031" label="合同结束时间"  format="Ymd"></odin:dateEdit>
<!--	    	<td><odin:checkbox property="choose_zhu" label="是否同时补缴工伤" onclick="changeMainBox()" /></td>-->
	   </tr>			     		   
	</table>
</odin:groupBox>	

<odin:groupBoxNew contentEl="specificinfo" property="mygroupBox1" title="业务信息修改" collapsible="true">
<div id="specificinfo">
	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:tabLayOut />
	   	<tr>
	   	<odin:hidden property="aae135" />
	   	<odin:hidden property="aac007" />
	   		<odin:hidden property="aac003" />
			<odin:hidden property="aac001" />
			<odin:hidden property="eac001" />
			<odin:hidden property="aae035" />
			<odin:hidden property="aac054" />
			<odin:hidden property="eab014" />
			<odin:hidden property="flag0" />
			<odin:hidden property="aae005" />
		<odin:hidden property="aaa029" />
		<odin:hidden property="check_gsbj" />
		</tr>
		 <tr>
		   <odin:select property="aac012" label="个人身份"  editor="false"  codeType="AAC012" required="true"  onchange="eac151check"/>
	       <odin:select property="eac066" label="参保身份" codeType="EAC066"  required="true" editor="false" onchange="change"/>
	  	   <odin:textEdit property="eac151" label="自谋职业临时征收号"  />
	   </tr>
	   <tr>
	   	  <odin:select property="aac013"  label="用工性质" codeType="AAC013" editor="false" required="true" value="2" onchange="addaac013"/>
	 	 <odin:select property="eac077" label="二乙" codeType="EAC077" editor="false"  value="0"/>
	   		<odin:select property="eac125" label="农婚知青标识" codeType="EAC125" editor="false" readonly="true"  value="0"/>
	   </tr>
	   <tr>
	     <odin:select property="eac147" label="征地人员标识" codeType="EAC147" editor="false"  value="0" readonly="true"/>
		 <odin:select property="eac148" label="居保标识" codeType="EAC148" editor="false"  value="0"  readonly="true"/>
		<odin:select property="eac075" label="公务员标记" codeType="EAC075" editor="false" value="1" readonly="false"  />
	   </tr>  
	   <tr> 
	   		<odin:select property="eac122" label="延时退休标志" codeType="EAC122" value="0"  readonly="false" />
	   		<odin:select property="eac070" label="人员状态"  editor="false"  codeType="EAC070" value="0" filter="(aaa102 in('0','2','4'))" readonly="false" value="0"/>
	   		<odin:textEdit property="aae006" label="地址" maxlength="100" size="" colspan="4" />
	   </tr>	
	   <tr>
	   <td colspan="2" align="center">
				<table>
					<tr>
						<odin:textEdit property="aae005_1" label="联系电话(固话)"
						               size="6" maxlength="4"  onchange="checkPhone_gu1()"/>
						<td nowrap>-</td>
						<odin:numberEdit property="aae005_2" maxlength="8" size="14"  onchange="checkPhone_gu2()"/>
					</tr>
				</table>
			</td>
			<odin:numberEdit property="eac101" label="手机" maxlength="11" required="true" onchange="checkPhone_shou()" />
			
			<odin:select property="aac011" label="学历" required="true" codeType="AAC011"/>
	   </tr> 
	</table>
</div>
</odin:groupBoxNew>



<odin:gridSelectColJs name="eaa018" codeType="EAA018" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list2"  width="784" height="250"  autoFill="false" beforeedit="changes"  afteredit="aic020changes"  title="可参保的险种" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="flag1" type="int" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aic001" />
	  <odin:gridDataCol name="aac008" />
	  <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aaz001" />
	  <odin:gridDataCol name="aaz159" />
	  <odin:gridDataCol name="aac001" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="aac013" />	
	   <odin:gridDataCol name="eaa018" />	
	   <odin:gridDataCol name="alerttime" />	
	  <odin:gridDataCol name="aaz289" />  	
	   <odin:gridDataCol name="aae180_upper" /> 
	    <odin:gridDataCol name="aae180_lower" />  
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aic020" />  	     	  	  
	  <odin:gridDataCol name="aac031" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list2"  width="30" dataIndex="check" editor="checkbox" edited="false" checkBoxClick="checkBoxClick"  checkBoxSelectAllClick="allcheckBoxClick"

editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  

editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="在保标志位" width="50" dataIndex="flag1"  hidden="true"

edited="false"/>

	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true"

edited="false"/>
	   <odin:gridColumn   header="默认选中" width="90" dataIndex="eaa018" hidden="true"

editor="select" codeType="EAA018" edited="false" />
	
	  <odin:gridColumn   header="人员参保状态" width="90" dataIndex="aac008" hidden="true"

editor="select" codeType="AAC008" edited="false" />
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" hidden="true"

codeType="EAC086" edited="true"/>
	  <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
	  <odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="true" hidden="true"/>
	 <odin:gridColumn  	 header="人员参保关系ID" width="70" dataIndex="aaz159"  hidden="true"

edited="false"/>
	  
	  <odin:gridColumn   header="用工形式" width="80" dataIndex="aac013"  editor="false"

editor="select" codeType="AAC013" edited="false"/>
 <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" 

editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  

editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false"

editor="select" codeType="AAZ289" edited="false" /> 
<odin:gridColumn   header="变更时间" width="80" dataIndex="alerttime" editor="number" edited="true"/>
 <odin:gridColumn   header="缴费基数" width="100" dataIndex="aic020" editor="number" edited="true" />
  <odin:gridColumn   header="视同缴费月数" width="120" dataIndex="aic001" editor="number"  edited="true"  

 required="true"/>
	
	   <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true"  

  hidden="true"/>
 <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  

  hidden="true"/>
	  <odin:gridColumn   header="缴费状态" width="70" dataIndex="aac031" editor="select"  hidden="true"

codeType="AAC031" edited="false" isLast="true" />
	</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>


	
		


<div id="ss" >  
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list"  width="784" height="220"  autoFill="false" title="人员参加的保险" >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aic001" />
	  <odin:gridDataCol name="aac033" />
	  <odin:gridDataCol name="eac070" />
	  <odin:gridDataCol name="aac008" />
	  <odin:gridDataCol name="aab050" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aaz001" />
	    <odin:gridDataCol name="aab004" />
	  <odin:gridDataCol name="aaz159" />
	  <odin:gridDataCol name="aac001" />
	  <odin:gridDataCol name="aac013" />	
	  <odin:gridDataCol name="aaz289" />  	 
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aic020" />  	     	  	  
	  <odin:gridDataCol name="aac031" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list"  width="30" dataIndex="check"  hidden="true"

editor="checkbox" edited="false"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="90" dataIndex="aae140"  

editor="select" codeType="AAE140" edited="false"/>
	 
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true"

edited="false"/>
	  <odin:gridColumn   header="开始日期" width="90" dataIndex="aae030" editor="date" hidden="true"

format="Y-m-d" edited="false"/>
	  <odin:gridColumn   header="视同缴费月数" width="90" dataIndex="aic001"  hidden="true"

edited="false" required="true"/>
	  <odin:gridColumn   header="首次参保日期" width="90" dataIndex="aac033"  hidden="true"

editor="date"  format="Y-m-d" edited="false"/>
	  <odin:gridColumn   header="享受待遇状态" width="90" dataIndex="eac070"  

editor="select" codeType="EAC070" edited="false"/>
	  <odin:gridColumn   header="人员参保状态" width="90" dataIndex="aac008" 

editor="select" codeType="AAC008" edited="false" />
  <odin:gridColumn   header="最后缴费时间" width="90" dataIndex="lasttime" editor="text" hidden="false"

edited="false" />
	  <odin:gridColumn   header="参保日期" width="90" dataIndex="aab050" editor="date" hidden="true"

edited="false" format="Y-m-d"/>
	  <odin:gridColumn   header="特殊标志" width="70" dataIndex="ezd001"  

editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" 

codeType="EAC086" edited="false"/>
	  <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
	  <odin:gridColumn   header="人员ID" width="70" dataIndex="aac001" edited="false" hidden="true"/>
	 <odin:gridColumn  	 header="人员参保关系ID" width="70" dataIndex="aaz159"  hidden="true"

edited="false"/>
	   <odin:gridColumn   header="单位名称" width="120" dataIndex="aab004" edited="false" />
	  <odin:gridColumn   header="用工形式" width="70" dataIndex="aac013"  

editor="select" codeType="AAC013" edited="false"/>
	  <odin:gridColumn   header="征缴规则参数类别" width="90" dataIndex="aaz289"  hidden="true"

editor="select" codeType="AAZ289" edited="false"/> 
	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="70" 

editor="select" codeType="AAB033" edited="false"/>
	  <odin:gridColumn   header="缴费基数" width="70" dataIndex="aic020" edited="false"/>
	  <odin:gridColumn   header="缴费状态" width="70" dataIndex="aac031" editor="select" 

codeType="AAC031" edited="false" isLast="true" />
	</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</div>


</odin:form>
<script>
	Ext.onReady(function(){
	var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
			time();
		odin.setSelectValue("aac050",'01');
		filterAae160();
		odin.reSetSelectData('eac066','');
		setAic020();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


