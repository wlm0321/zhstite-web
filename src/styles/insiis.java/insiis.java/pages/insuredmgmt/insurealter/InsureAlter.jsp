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
<body>
<odin:base>
<script type="text/javascript" src="InsureAlter.js"></script>
<script type="text/javascript" src="getEab001KeyAndValueStub.js"></script>
<script type="text/javascript" src="getPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="getPersonnelInsuranceInfoExceptAaz001Stub.js"></script>
<script type="text/javascript" src="checkPersonIsRetireOrNotStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)"  isLast="true" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInsureInfo" onPersonCleared=""/>

<odin:form action="/com/insigma/siis/local/module/insuredmgmt/insurealter/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="eab001" label="单位编号"   required="true" onblur="getAae044"  />  
				 <odin:textEdit property="aae044" label="单位名称" readonly="true"  />
				 <odin:dateEdit property="aae035" label="变动日期" onchange="changeAae035(this)" required="true"/>
				 <odin:hidden property="aac001" name="insureAlterForm_ins"/>
				 <odin:hidden property="eab001_old" />
				 <odin:hidden property="eac001" />
				 <odin:hidden property="aac003"/>
				 <odin:hidden property="row" />
				 <odin:hidden property="flag" />
			   </tr>
			   <tr>
			     <odin:textEdit property="aae013" label="备注" size="" colspan="6"/>
			   </tr>		    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>


<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:separator /> 
  <odin:buttonForToolBar text="过滤险种信息" handler="filterAae140InGrid" ></odin:buttonForToolBar> 
  <odin:separator />
  <odin:buttonForToolBar text="取消险种过滤" handler="cancelAae140InGrid" isLast="true"></odin:buttonForToolBar>  
</odin:toolBar>
<odin:editgrid property="ab02" topBarId="myToolBar"  width="784" height="185" autoFill="false"   beforeedit="filterAaz289" afteredit="filterAae180">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="updateFlag" />
  <odin:gridDataCol name="aae030" />   
  <odin:gridDataCol name="aae180" />
  <odin:gridDataCol name="aae044"/>
  <odin:gridDataCol name="eab001"/>
  <odin:gridDataCol name="aac013" />
  <odin:gridDataCol name="aaz157"/>
  <odin:gridDataCol name="eac066" />
  <odin:gridDataCol name="aab033"/>  
  <odin:gridDataCol name="aaz289"/>
  <odin:gridDataCol name="aae200" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	  <odin:gridColumn header="选择"  width="50" dataIndex="check" editor="checkbox" edited="true"/>
	  <odin:gridColumn  id="yes" header="险种"  width="70" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
	  <odin:gridColumn  header="修改标志" width="80" dataIndex="updateFlag"  editor="text" hidden="true" edited="false"/>
	  <odin:gridColumn  header="参保时间" width="80" dataIndex="aae030"  editor="text"  edited="true"/>
	  <odin:gridColumn  header="缴费基数" width="80"  dataIndex="aae180" editor="text" edited="false"/>
	  <odin:gridColumn  header="参保单位" width="120" dataIndex="aae044" edited="false"/>
	  <odin:gridColumn  header="单位编码"  width="80" dataIndex="eab001" editorId="eab001_filter" hidden="true" edited="false"/>
	  <odin:gridColumn  header="用工形式"  width="100" dataIndex="aac013"  edited="true" editor="select" codeType="AAC013"/>
	  <odin:gridColumn  header="人员保险明细ID"  dataIndex="aaz157"  hidden="true" edited="false"/>
	  <odin:gridColumn  header="参保身份" width="100" dataIndex="eac066" codeType="EAC066" edited="true" editor="select" />
	  <odin:gridColumn  header="征缴方式" width="100" dataIndex="aab033" codeType="AAB033" edited="true" editor="select" width="100"/>
	  <odin:gridColumn  header="缴费比例" width="200" dataIndex="aaz289" editorId="aaz289_filter" editor="select" codeType="AAZ289" edited="true" />
	  <odin:gridColumn  header="视同缴费月数" width="80" dataIndex="aae200"  editor="text" renderer="gridEdit" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>



<odin:editgrid property="ab02_other" title="其他单位参保险种信息" width="784" height="145" autoFill="false"  >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aae140" />
  <odin:gridDataCol name="aae030" />   
  <odin:gridDataCol name="aae180"/>
  <odin:gridDataCol name="aae044"/>
   <odin:gridDataCol name="aab033"/>
  <odin:gridDataCol name="aaz289" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  id="yes" header="险种"  width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  <odin:gridColumn  header="参保时间" width="100" dataIndex="aae030" edited="false"/>
  <odin:gridColumn  header="缴费基数" width="100"  dataIndex="aae180" edited="false"/>
  <odin:gridColumn  header="参保单位" width="200" dataIndex="aae044" edited="false"/>
  <odin:gridColumn  header="征缴方式" dataIndex="aab033" codeType="AAB033" edited="true" editor="select" width="100"/>
  <odin:gridColumn  header="缴费比例" width="100" dataIndex="aaz289" editor="select" codeType="AAZ289" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>
<odin:hidden property="assistanceflag" value="0"/>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
       odin.ext.getCmp('eab001_combo').addListener('change',getAae044);	
       insertAae035();
	});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

