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
<script type="text/javascript" src="personread.js"></script>
<script type="text/javascript" src="checkaaz001Stub.js"></script>
<script type="text/javascript" src="findEac066Stub.js"></script>
<script type="text/javascript" src="getUnitsStub.js"></script>
<script type="text/javascript" src="getPersonRegStub.js"></script>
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
<odin:form  action="/com/insigma/siis/local/module/insuredmgmt/fpcdatacheck/SaveAction.do?method=save" method="post">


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
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in('01'))"   required="true" 
	     onchange="filterAae160" />  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false" value="" required="true" />
		  <odin:select property="aac013"  label="用工性质" codeType="AAC013" editor="false" required="true" value="2" onchange="addaac013"/>
		 </tr>
	   <tr>
	   	<odin:dateEdit property="aac007" label="参加工作日期" format="Ymd"  readonly="true" maxlength="8" />
	   	<odin:dateEdit property="aac033" label="首次参保日期" format="Ymd"   readonly="false" maxlength="8" onchange="changeTime()" />
	   </tr>	
	   <tr>
	   	<odin:dateEdit property="aab050" label="进单位参保日期" format="Ymd"  readonly="false" maxlength="8" onchange="changeTime()" />
	   	<odin:dateEdit property="aae030" label="离开单位日期" format="Ymd"   readonly="false" maxlength="8" onchange="changeTime()" />
	   </tr>
	     <tr>
	  			   	<td>
	  			   	<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
	  			    	<odin:select property="aac012" label="个人身份"    codeType="AAC012"   required="true" onchange="eac151check()"/>	
				     	<odin:select property="eac066" label="参保身份"    codeType="EAC066"    required="true" />
				   	</table>
				   	</td>
				   </tr>		     		   
	</table>
</odin:groupBox>	
	   		<odin:hidden property="aac003" />
			<odin:hidden property="aac001" />
			<odin:hidden property="eac001" />
			 <odin:hidden property="eab014" />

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
<odin:editgrid property="list2"  width="784" height="250"  autoFill="false"    >
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140" />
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
	  <odin:gridDataCol name="aaz289" />  	
	   <odin:gridDataCol name="aae180_upper" /> 
	    <odin:gridDataCol name="aae180_lower" />  
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aic020" />  	     	  	  
	  <odin:gridDataCol name="aac031" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list2"  width="30" dataIndex="check"  editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" hidden="true" codeType="EAC086" edited="true"/>
	  <odin:gridColumn   header="组织ID" width="70" dataIndex="aaz001" edited="false" hidden="true"/>
	  <odin:gridColumn   header="用工形式" width="80" dataIndex="aac013"  editor="false" editor="select" codeType="AAC013" edited="false"/>
 	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" editor="select" codeType="AAB033" edited="false"/>
	  <odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
	  <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true"  hidden="true"/>
      <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"  hidden="true" isLast="true"/>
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
	document.getElementById("aaa").style.display="none";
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



