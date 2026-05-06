<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:MDParam></odin:MDParam>
<odin:head/>
</head>
<script type="text/javascript" src="batchtransfer.js"></script>
<script type="text/javascript" src="getOrgInsureInfoStub.js"></script>
<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<script type="text/javascript" src="checkTwoOrganizationInsureStateStub.js"></script>
<body>
<odin:base>
<tags:ShortcutKey/>
 <table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
  </table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
    <odin:buttonForToolBar  text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar handler="save" text="保存(<U>S</U>)" iconCls="iconToolBarBtnSave"  isLast="true"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/batchtransfer/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="原单位">
		    <iframe id="other"  name="other" frameborder='0' width='100%' height='35' src='<%=ctxpath%>/pages/organizationmgmt/batchtransfer/BatchTransfer_otherOrg.jsp'></iframe>
		    <table id="org" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
	           <odin:textEdit property="eab001_from" label="原单位编码"/>
	           <odin:textEdit property="aae044_from" label="原单位名称" colspan="4" size="65"/>
		    </table>
		</odin:groupBox>
	    <odin:groupBox title="目标单位">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
                  <tags:BasicCorpInfoSimple dispWidth="552" selectSuccess="getPersonInfo" selectFailure="orgSearch"/>
			   </tr>
		    </table>            
		</odin:groupBox> 
	    <odin:groupBox title="转移条件">
			<table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">		   
			   <tr>
	              <td><input type="checkbox" name="oldinsure" checked='checked' onclick="changeOldInsure()"/><font size="2">转移后参保情况与原单位相同</font></td>    
	              <td><input type="checkbox" name="newinsure" onclick="changeNewInsure()"/><font size="2">转移后参保情况根据目标单位参保险种</font></td>
	              <td><input type="checkbox" name="transferretire" checked='checked' onclick="changeTransfer()"/><font size="2"/>转移退休人员到目标单位(勾中：是)</font></td>                 
			   </tr>
		    </table>            
		</odin:groupBox> 		
		<div id="div_grid1"></div>	
		<div id="div_grid2"></div>	
		<odin:hidden property="aaz001_from"/>	
        <odin:hidden property="aaz001_to"/>
        <odin:hidden property="insureFlag" value="old"/>
        <odin:hidden property="retireFlag" value="1"/>			
     </td> 
  </tr>
</table>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab453" codeType="AAB453" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac012" codeType="AAC012" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" title="目标单位参保险种" width="784" height="160" applyTo="div_grid1" topBarId="myToolBar"  autoFill="false">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="eac066" /> 
	  <odin:gridDataCol name="aae180" /> 
	  <odin:gridDataCol name="aaz289"  /> 
	  <odin:gridDataCol name="aab033"/>
	  <odin:gridDataCol name="aac033"/>   
	  <odin:gridDataCol name="eaz036"/> 
	  <odin:gridDataCol name="aab453" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="selectall" gridName="ab02" width="50" dataIndex="check" editor="checkbox" edited="true"/>
	  <odin:gridColumn  id="yes" header="险种类型" dataIndex="aae140" editor="select"  edited="false" width="100" />
	  <odin:gridColumn  header="参保身份"  dataIndex="eac066" codeType="EAC066" edited="true" editor="select" width="100"/>
	  <odin:gridColumn  header="缴费基数"  dataIndex="aae180"  edited="true" editor="text" width="100"/>
	  <odin:gridColumn  header="征缴费率" dataIndex="aaz289" codeType="AAZ289"  edited="true" editor="select" width="150"/>
	  <odin:gridColumn  header="征缴方式" dataIndex="aab033" codeType="AAB033" edited="true" editor="select" width="150"/>
	  <odin:gridColumn  header="参保日期" dataIndex="aac033" hidden="true" width="80"/>
	  <odin:gridColumn  header="补缴开始年月" dataIndex="eaz036" hidden="true" width="80"/>
	  <odin:gridColumn  header="缴费周期" dataIndex="aab453"  edited="true" editor="select" codeType="AAB453" width="100" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:editgrid property="ac01" title="人员基本信息" applyTo="div_grid2" width="784" height="300" autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="eac001" />  
  <odin:gridDataCol name="aac001" /> 
  <odin:gridDataCol name="aae135"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aac006"/> 
  <odin:gridDataCol name="aac007"/> 
  <odin:gridDataCol name="aac009" /> 
  <odin:gridDataCol name="aac012"/> 
  <odin:gridDataCol name="aac013" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn id="yes" header="selectall" gridName="ac01" width="50" dataIndex="check" editor="checkbox" edited="true"/>
  <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="人员ID"  dataIndex="aac001" hidden="true" width="80"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="140"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="性别" dataIndex="aac004" codeType="AAC004" editor="select" edited="false" width="50"/>  
  <odin:gridColumn  header="出生日期" dataIndex="aac006" width="100"/>
  <odin:gridColumn  header="参加工作日期" dataIndex="aac007" width="100"/>
  <odin:gridColumn  header="户口性质" dataIndex="aac009" codeType="AAC009" editor="select" edited="false"  width="100"/>
  <odin:gridColumn  header="个人身份" dataIndex="aac012" codeType="AAC012" editor="select" edited="false"  width="100"/>
  <odin:gridColumn  header="在其它单位参保的险种" dataIndex="aac013"  editor="text" edited="false"  width="500" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>
</odin:form>
<odin:hidden property="aaz001_from1"/>
<odin:hidden property="eab001_from1"/>	
<odin:hidden property="aae044_from1"/>	
<odin:hidden property="aaz001_to1"/>
<odin:hidden property="qianfeiFlag"/>	
</odin:base>

</body>
</html>

<tags:SysCalControl/>

