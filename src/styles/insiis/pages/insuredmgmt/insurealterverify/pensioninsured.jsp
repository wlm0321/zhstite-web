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
<script type="text/javascript" src="pensioninsured.js"></script>
<script type="text/javascript" src="sycheckaaz001Stub.js"></script>
<script type="text/javascript" src="setAic020ValueStub.js"></script>
<script type="text/javascript" src="getysUnitsStub.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="checkAac001Stub.js"></script>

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
<odin:form  action="/com/insigma/siis/local/module/insuredmgmt/insurealterverify/SaveAction.do?method=save" method="post">


<odin:groupBox title="单位查询">
			<table width="97%" border="0" cellpadding="0" cellspacing="0">
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch" dispWidth="520"/>
			   </tr>
		    </table>
	    </odin:groupBox>

<odin:hidden property="aac003" />
<odin:hidden property="aac001" />
<odin:hidden property="aaz001_1" />
<odin:hidden property="eac001" />
<odin:hidden property="aae135" />
	

<odin:groupBox title="所属行政区域信息">
			<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			   <tr>
			   	 <odin:select property="aab301" label="所属行政区代码" codeType="AAB301" editor="false" onchange="getEab009()"/>
				 <odin:select property="eab009" label="所属镇/街道" codeType="EAB009" editor="false"  onchange="getEab030()"/>
				 <odin:select property="eab030" label="所属社区/村"  codeType="EAB030" editor="false" />
			   </tr>
			   <tr>
			     <odin:select property="aac013"  label="用工性质" codeType="AAC013" editor="false"  value="2"/>
			     <odin:select property="aac012" label="个人身份"  editor="false"  codeType="AAC012"  value="98" readonly="true"/>
	       		<odin:select property="eac066" label="参保身份" codeType="EAC066"  readonly="true" value="150"  />
			   </tr>
			    <tr>
			     <odin:select property="eac300"  label="未参加企业养老保险人员" codeType="EAC300" editor="false"  value="0"/>
			     <odin:select property="eac301"  label="本省退伍军人" codeType="EAC301" editor="false"  value="0"/>
	       		 <odin:numberEdit property="aac022" label="军龄"   value="0"  />
			   </tr>
			    <tr>
			     <odin:select property="eac303"  label="本省部分离开单位" codeType="EAC303" editor="false"  value="0"/>
			     <odin:select property="eac302"  label="本省下乡知青" codeType="EAC302" editor="false"  value="0"/>
	       		 <odin:numberEdit property="eac304" label="知青下乡年限"    value="0"  />
			   </tr>
			   <tr>
	                <odin:numberEdit property="aae005" label="联系电话(固话)" maxlength="8"  />
					<odin:numberEdit property="eac101" label="手机" maxlength="11" onchange="checkPhone_shou()" />
				    <odin:textEdit property="aae006" label="地址" maxlength="100" size="" colspan="4" />
	   </tr> 
			   <tr>
			   <odin:numberEdit  property="aic020"  label="申报缴费基数"   required="true" onchange="aic020check()"/>
	   			<odin:dateEdit property="aae035" label="业务期" format="Ym"  readonly="true" />
	   			</tr>	
		 </table>
</odin:groupBox>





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
<odin:editgrid property="list2"  width="784" height="250"  autoFill="false"  title="参加的工伤险种" >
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
	   <odin:gridDataCol name="eaa018" />	
	  <odin:gridDataCol name="aaz289" />  	
	  <odin:gridDataCol name="aab033" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridColumn header="selectall" gridName="list2"  width="30" dataIndex="check" editor="checkbox" edited="false" 
editor="checkbox" edited="true"/>
	  <odin:gridColumn   id="yes" header="险种类型" width="100" dataIndex="aae140"  
editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" hidden="true" edited="false"/>
	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" hidden="true" codeType="EAC086" edited="true"/>
 <odin:gridColumn   header="征收方式" dataIndex="aab033"  width="80" 
editor="select" codeType="AAB033" edited="false"/>
<odin:gridColumn   header="特殊标志" width="80" dataIndex="ezd001"  
editor="select" codeType="EZD001" edited="false"/>
	  <odin:gridColumn   header="征缴费率" width="250" dataIndex="aaz289"  editor="false" editor="select" codeType="AAZ289" edited="false"/> 
	   <odin:gridColumn   header="缴费基数" width="100" dataIndex="aic020" editor="number" edited="true" />
	   <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="true"   hidden="true"/>
 <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="true"   hidden="true" isLast="true"/>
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
			time();
			setAic020();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>




