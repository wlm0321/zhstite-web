<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>特殊病黑名单管理</title>
<odin:head/>
<script type="text/javascript" src="espQueryStub.js"></script>
<script type="text/javascript" src="EspecialBlackListMgmt.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialblacklistmgmt/SaveListAction.do?method=saveList" method="post">
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:hidden property="aac001"/>
<odin:hidden property="flag"/>
<script>
	function doSave(){
		odin.reset();
		}
	function openDiseaseInfoCommonQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openDiseaseInfoCommonQueryAction.do?a=1",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
		if(rs){
			document.all.aka120.value=rs.aka120;
			odin.setSelectValue("aka121",rs.aka121);
			}
		}
    function getInfo2(record,index){
    	document.all.aka120.value=record.get('key');
		odin.setSelectValue("aka121",record.get('value'));
		}
</script>
<table width="98%" >
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="getInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <odin:select property="aka121" displayField="value" minChars="2" onchange="getInfo2" url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl" hideTrigger="true" size="23" required="true" label="疾病名称"></odin:select>
			   	  <td><a href=javascript:openDiseaseInfoCommonQuery();><font size="2">高级</font></a></td><odin:hidden property="aka120"/>
			     <odin:textEdit property="qfje" label="起付金额" size="20"/>
			     <td></td>
			     <td colspan="2">
			        <table>
			          <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="10" onkeydown="doTab(this)" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="10" onkeydown="doTab(this)" onblur="doAae031(this)"/>
					  </tr>
			        </table>
			     </td>
			     <td></td>
			   </tr>
			   	<tr>
                 <odin:select property="eaz026" label="黑名单标志" codeType="EAZ026" size="20"/>
                 <td width="600" colspan="2"></td>
                 <td></td>
                 <td></td>
                 <td colspan="0"><odin:button text="查询(<U>Q</U>)" handler ="getInfo" /></td>
                 <td colspan="0"><odin:button text="清空" handler ="doSave" /></td>
               </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026"></odin:gridSelectColJs>
<odin:editgrid property="grid1" autoFill="false" rowDbClick="itemQuery" title="特殊病报销费用信息" collapsible="false" bbarId="pagetoolbar" width="767" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aaz308"/>
  <odin:gridDataCol name="eaz026"/>
  <odin:gridDataCol name="eaa033" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />   
  <odin:gridDataCol name="akc196"  />
  <odin:gridDataCol name="ljfy" type="float" /> 
  <odin:gridDataCol name="jbcs" type="float" /> 
  <odin:gridDataCol name="bxje" type="float" /> 
  <odin:gridDataCol name="aae013" isLast="true"/> 
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="选择"  width="40" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
  <odin:gridColumn  header=""  dataIndex="aac001" hidden="true"/>
  <odin:gridColumn  header=""  dataIndex="aaz308" hidden="true"/>
  <odin:gridColumn  id="yes" header="黑名单标志" codeType="EAZ026" editor="select" edited="false" dataIndex="eaz026" width="80"/>
  <odin:gridColumn  header="开始时间"  dataIndex="eaa033" width="80"/>
  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
  <odin:gridColumn  header="特殊病种" dataIndex="akc196" width="80"/>
  <odin:gridColumn  header="累计医保费用"  dataIndex="ljfy" width="80"/>
  <odin:gridColumn  header="累计特殊病次数"  dataIndex="jbcs" width="80"/>
  <odin:gridColumn  header="累计报销金额"  dataIndex="bxje" width="80"/>
  <odin:gridColumn  header="备注"  dataIndex="aae013" editor="text" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
				{
			        data:[]
			    }
</odin:gridJsonData>		
</odin:editgrid>

<table border="0" id="myform" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="560"></td>
    <td width="40"><odin:button property="jr" text="加入黑名单" handler ="addBlack" /></td>
    <td width="40"><odin:button property="cx" text="撤消黑名单" handler ="cancelBlack" /></td>
   </tr>
</table>  
</odin:form>
<script>
	Ext.onReady(function(){
    	odin.setSelectValue("eaz026","0");
    	var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		document.all.ake010_end.value=sysdate;
	});
</script>
</odin:base>
</body>
</html>

