<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
   
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>实习生老人工伤</title>
<script type="text/javascript" src="shixishenglaorengs.js"></script>
<script type="text/javascript" src="getab02InfoStub.js"></script>
<script type="text/javascript" src="getBaseInfoStub.js"></script>
<script type="text/javascript" src="checkStub.js"></script>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="savebefor" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/shixishenglaorengs/SaveAction.do?method=save" method="post">
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo"  />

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
	     <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" value='01' editor="false"  filter="(aaa102 in('01','02','03','04','20','21'))"   required="true" />  
		 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"   editor="false" value='10'  />
		  <odin:numberEdit  property="aic020"  label="申报缴费基数"   required="true" readonly="true"/>
		 </tr>
	   <tr>
	   	<odin:dateEdit property="aae035" label="变更年月" format="Ym"   maxlength="6" />
	   	<odin:textEdit property="aae013" label="备注" />
	   	<odin:hidden property="aac001"/> 
	   	<odin:hidden property="aac006"/> 
	   	<odin:hidden property="aae135"/> 
	   	<odin:hidden property="eac001"/> 
	   	<odin:hidden property="flag"/> 
	   	<odin:hidden property="list2data"/> 
	   </tr>			     		   
	</table>
</odin:groupBox>


<odin:groupBox  title="业务信息修改" >

	<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <odin:tabLayOut />
	   	
		 <tr>
		   <odin:select property="aac012" value='21' label="个人身份"  editor="false"  codeType="AAC012" required="true" />
	       <odin:select property="eac066" label="参保身份" codeType="EAC066" filter=" aaa102 in('160','170')" required="true" editor="false" onchange="eac066change"/>
	   	   <odin:select property="eac070" label="人员状态"  editor="false"  codeType="EAC070" value="0" filter="(aaa102 in('0','2','4'))" readonly="false" value="0"/>
	   </tr>
	   <tr>
	   	  <odin:select property="aac013"  label="用工性质" codeType="AAC013" editor="false" required="true" value="2"/>
	   </tr>	  
	</table>
</odin:groupBox>



<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ead001" codeType="EAD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="list2"  width="784" height="250"  autoFill="false"    title="可参保的险种" >
<odin:gridJsonDataModel>
	  <odin:gridDataCol name="aae140" />
	  <odin:gridDataCol name="aaa027" />
	  <odin:gridDataCol name="aab033" />
	  <odin:gridDataCol name="aaz289" />
	  <odin:gridDataCol name="ezd001" />
	  <odin:gridDataCol name="eac086" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list2"  width="30" dataIndex="check" editor="checkbox" edited="false" 
  	  checkBoxClick="checkBoxClick"  checkBoxSelectAllClick="allcheckBoxClick" editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" edited="false"/>
	  <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" editor="select" codeType="AAB033" edited="false"/>	
	  <odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false" /> 
	  <odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" codeType="EAC086" edited="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/> 


