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
<script type="text/javascript" src="batchterminate.js"></script>
<script type="text/javascript" src="checkOrgInsureStateStub.js"></script>
<script type="text/javascript" src="getPersonInfoByAaz001Stub.js"></script>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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
    <odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
    <odin:buttonForToolBar  text="盘片导入(<u>X</u>)" handler="excuteExcel" />
	<odin:buttonForToolBar  text="保存(<u>S</u>)" iconCls="iconToolBarBtnSave" handler="save" isLast="true"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/batchterminate/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <tags:BasicCorpInfoSimple dispWidth="550" selectSuccess="checkOrgInsuresState" selectFailure="orgSearch"/>
			   </tr>			    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>

  <tr>
	<td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050" filter="(aaa102>=20 and aaa102<30)" value="22" readonly="true" disabled="true" required="true" onchange="filterAae160"/>  
				 <odin:select property="aae160" label="变动原因" codeType="AAE160" filter="(aaa102>=200 and aaa102<=300)" value="221" required="true" />
				 <odin:dateEdit property="aae035" label="缴费截止日期"  required="true" onchange="changeAae035InGrid(this)"/>
			   </tr>
			   <tr>
			     <odin:select property="aab033" label="征收方式" codeType="AAB033" value="4" required="true" onchange="changeAab033"/> 
			     <td nowrap="nowrap"><odin:checkbox label="退费" property="backMoney" onclick="changeBackMoney()" /></td> 
			     <td nowrap="nowrap"><odin:checkbox label="不使用导盘" property="impExcelFlag" onclick="changeFlag()" /></td>
			     <odin:hidden property="checkFlag" value="false"/>
			     <odin:hidden property="check" value="false"/>
			   </tr>			   			    		   
			</table>
		</odin:groupBox>
    </td>
  </tr>
  
  <tr valign="top">
      <td>
       <odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证>)">
		<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <tr>
		     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
		   </tr>			    		   
		</table>
       </odin:groupBox>
     </td>
    </tr> 
</table>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>
  <odin:buttonForToolBar text="过滤未选中的人员" handler="filterPersonInGrid"></odin:buttonForToolBar>
  <odin:separator />
  <odin:buttonForToolBar text="取消过滤"  handler="excuteExcel"  isLast="true"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid property="ac01" topBarId="myToolBar" title="参保人员列表" width="784" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="aae035"/>
  <odin:gridDataCol name="aab033"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"  dataIndex="check" gridName="ac01" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="人员ID" hidden="true" dataIndex="aac001" width="50"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="100"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="130"/>
  <odin:gridColumn  header="变动日期" dataIndex="aae035" editor="date" hidden="true" width="100"/>
  <odin:gridColumn  header="征收方式" dataIndex="aab033" editor="select" codeType="AAB033" width="130"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<odin:hidden property="eab001_" />
<script>
	Ext.onReady(function(){
	    document.all.eab001_.value='<%=request.getParameter("eab001")%>';
		var eab001=document.all.eab001_.value;
		if(eab001!="null"&&eab001!=""){
		    document.all.eab001.value=eab001;
			odin.Ajax.request(contextPath+"/com/insigma/siis/local/module/common/search/GetCorpInfoByCodeAction.do?method=getCorpInfoByCode",
							{'eab001':eab001},getCorpInfoSuccess,getCorpInfoFailure);
		}
	    insertAae035();	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

