<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>报销业务受理信息</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="CardReadAccept.js"></script>
<script type="text/javascript" src="queryCardInfoStub.js"></script>
<script type="text/javascript" src="getTelStub.js"></script>

<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getAae010Stub.js"></script>
<script type="text/javascript" src="getEac014Stub.js"></script>
<script type="text/javascript" src="getEaz049Stub.js"></script>
<script type="text/javascript" src="getEaz050Stub.js"></script>
<script type="text/javascript" src="getBankInfoStub.js"></script>
<script type="text/javascript" src="delStub.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="P" alt="true"  fn="printInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true"  fn="queryInfo" ></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="saveInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />	
	     <odin:opLogButtonForToolBar  />
	     <odin:buttonForToolBar text="打印(<U>q</U>)" handler="printInfo" />
	     <odin:buttonForToolBar text="删除(<U>q</U>)" handler="deleteywsl" iconCls="iconToolBarBtnSave"/>	
	     <odin:buttonForToolBar text="更新(<U>q</U>)" handler="update" iconCls="iconToolBarBtnSave"/>	
		 <odin:buttonForToolBar text="新增(<U>S</U>)" handler="saveInfo" iconCls="iconToolBarBtnSave" isLast="true" />
</odin:toolBar>

<tags:BasicMedDuKaInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong" />

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SaveCardInfoAction.do?method=saveCardInfo" method="post">
<div id="basicinfo">
 <table cellspacing="4">

 	<tr id="tr1">	
 		<odin:dateEdit property="aae030" label="生效时间" format="Y-m-d" size="15" onkeydown="doTab1(this)"  onchange="time(this)"  readonly="true" />
 		<odin:dateEdit property="aae031" label="失效时间" format="Y-m-d" size="15"  readonly="true" /> 
 		<odin:select property="aka130" codeType="aka130" label="报销类型" required="true" size="15" filter=" aaa102 in('12','13','15','17','21','23','26','27','28') " />
 	</tr> 

 	<tr>
 	    <odin:select property="ake013" codeType="ake013" label="报销原因" size="15"/>
 	    <odin:select property="sakb020" codeType="akb020"  hideTrigger="true"  colspan="4"  minChars="2"  url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl"  onchange="getInfo1" size="55" label="就诊医院"    />
       <odin:textEdit property="gaoji1" label="&nbsp;<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />					     		     		                    			
 	</tr>	
 	
 	<tr>
<!-- 		<odin:textarea property="aae013" label="联系信息"  maxlength="100"  rows="4" colspan="9"/>-->
			<odin:numberEdit property="eac101" label="医保联系手机"  />	  
			<odin:textEdit property="aae0142" label="医保其他联系电话"  />	  
 	</tr>
 	
 	<tr>
 	 <odin:hidden property="aaz107" />
 	 <odin:hidden property="aae044" /> 	
 	 <odin:hidden property="aac001" /> 	
 	 <odin:hidden property="aac004" />
 	 <odin:hidden property="aae135" />
 	 <odin:hidden property="aac003" /> 	
 	 <odin:hidden property="eac001" /> 	
 	 <odin:hidden property="akc021" /> 	
 	 <odin:hidden property="eae020" /> 
 	 <odin:hidden property="eke058" />
 	 <odin:hidden property="yongduka"/>
 	 <odin:hidden property="flag"/>
 	 <odin:hidden property="aae610" />
 	 <odin:hidden property="sfysy" />
 	 </tr> 	
</table>
  <table>

	<tr>
		<odin:textEdit property="aae005" label="申请人与参保人关系" maxlength="100" size="18" />
		<td nowrap="nowrap" align=right><odin:checkbox property="ekz001_1" label="意外伤害" /></td>
		<odin:hidden property="ekz001"/>
	</tr>
 	<tr>	
 	   <odin:numberEdit property="aae600" label="门诊发票原件"  />
 	   <odin:hidden property="aae601"/>
 	    <odin:numberEdit property="aae602" label="金额"   />
 	</tr> 
 	<tr>	
 	   <odin:numberEdit property="aae604" label="住院发票原件"  />
 	    <odin:numberEdit property="aae607" label="金额"   />
 	</tr> 
 	<tr>		  
 	   <td nowrap="nowrap" align=right><odin:checkbox property="aae605_1" label="清单"   /></td>
 	   <odin:hidden property="aae605"/>
	    <td nowrap="nowrap" align=right><odin:checkbox property="aae606_1" label="出院小结"   />	</td>  
	    <odin:hidden property="aae606"/>	   
 	    <odin:textEdit property="aae608" label="备注"   /> 	   
 	</tr> 

</table>
 </div>
 
 <div id="payinfo">
 <table cellspacing="4">
 	<tr>
 		
		<odin:select property="aae145" label="支付方式" codeType="AAE145" filter=" aaa102 in('11','23')" onchange="getbank" />
		<td>
		<odin:button handler="changeBank" text="高级"></odin:button>
		</td>
 	</tr>
 	 <tr>
 		<odin:select property="eaz050" codeType="EAZ050" label="属性" editor="false" onchange="getbank2"/>
 		<odin:select property="aae008" codeType="AAE008" editor="false" label="开户银行名称" readonly="true" />
 		<odin:textEdit property="eaz049" label="异地开户银行" readonly="true"/>
 	</tr>
 	<tr>
		<odin:textEdit property="aae009" label="账户户名" readonly="true"/>
		<odin:textEdit property="aae010" label="银行帐号" readonly="true" />
	</tr>

</table>

 </div>
 
 
 <div id="info">
 <table cellspacing="4">
 	<tr>
			<odin:textEdit property="aae0052" label="绑定手机"  readonly="true"/>	  
 	</tr>

</table>

 </div>
 
 
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="业务受理信息" collapsible="true"/>
<odin:groupBoxNew contentEl="payinfo" property="mygroupBox1" title="支付信息" collapsible="true"/>
<odin:groupBoxNew contentEl="info" property="mygroupBox2" title="其他部门共享信息" collapsible="true"/>
</odin:form>

<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake013" codeType="AKE013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz050" codeType="EAZ050" ></odin:gridSelectColJs>
<odin:gridWithPagingTool property="grid1" autoFill="false" title="已受理信息"  rowDbClick="doDbClick" topToolBar="false"  url="/common/pageQueryAction.do?method=query"  
                         pageSize="4" width="768" height="320" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="sfysy" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="ake013" />
  <odin:gridDataCol name="akb020" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="aae014" />
  <odin:gridDataCol name="ake008"   />
  <odin:gridDataCol name="ake007"   />
  <odin:gridDataCol name="ake006"   />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aae145" />
  <odin:gridDataCol name="aae006" />
  <odin:gridDataCol name="aae610" />
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="eaz049" />
  <odin:gridDataCol name="eaz050" />
  <odin:gridDataCol name="aae009" />
  <odin:gridDataCol name="aae010" />
  <odin:gridDataCol name="aae005" />
  <odin:gridDataCol name="ekz001" />
  <odin:gridDataCol name="aae600" />
  <odin:gridDataCol name="aae602" />
  <odin:gridDataCol name="aae604" />
  <odin:gridDataCol name="aae607" />
  <odin:gridDataCol name="aae606" />
  
  <odin:gridDataCol name="eke058" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="是否已使用" dataIndex="sfysy" width="80"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae014" width="80"/>
  <odin:gridColumn  header="受理号" dataIndex="aae610" width="80"/>
  <odin:gridColumn  header="社保编号" dataIndex="eac001" width="80"/>
  <odin:gridColumn  header="生效时间"  dataIndex="aae030" width="80"/>
  <odin:gridColumn  header="失效时间"  dataIndex="aae031" width="80"  />
  <odin:gridColumn  header="相关信息"  dataIndex="aae006" width="80"  />
  <odin:gridColumn  header="报销原因" dataIndex="ake013" width="60" editor="select" edited="false" codeType="AKE014" />
  <odin:gridColumn  header="就诊医院" dataIndex="akb020" width="120"/>
  <odin:gridColumn  header="姓名"    dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="身份证"  dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="性别"    dataIndex="aac004" codeType="aac004" editor="select" edited="false"  width="34"/>
<!--  <odin:gridColumn  header="受理资料" dataIndex="slzl"   width="200" />-->
  <odin:gridColumn  header="支付方式"  dataIndex="aae145" width="80" codeType="AAE145" editor="select" edited="false"/>
  <odin:gridColumn  header="开户银行名称"    dataIndex="aae008" width="80"/>
  <odin:gridColumn  header="异地开户银行"  dataIndex="eaz049" width="80"  hidden="true"/>
  <odin:gridColumn  header="属性"    dataIndex="eaz050" width="80" codeType="EAZ050" editor="select" edited="false"/>
  <odin:gridColumn  header="账户户名"    dataIndex="aae009" width="80"/>
  <odin:gridColumn  header="银行帐号"    dataIndex="aae010" width="80"/>
  <odin:gridColumn  header="发票张数" dataIndex="ake008" width="80" hidden="true"/>
  <odin:gridColumn  header="清单" dataIndex="ake007" width="80" hidden="true" />
  <odin:gridColumn  header="出院小结" dataIndex="ake006" width="80" hidden="true" />
  <odin:gridColumn  header="联系信息" dataIndex="aae013" width="200"  />
  <odin:gridColumn  header="受理编号" dataIndex="eke058"  width="100" hidden="true" />
   <odin:gridColumn  header="申请人与参保人关系"    dataIndex="aae005" width="80"/>
   <odin:gridColumn  header="意外伤害"    dataIndex="ekz001" width="80"/>
   <odin:gridColumn  header="门诊发票原件"    dataIndex="aae600" width="80"/>
   <odin:gridColumn  header="门诊金额"    dataIndex="aae602" width="80"/>
   <odin:gridColumn  header="住院发票原件"    dataIndex="aae604" width="80"/>
   <odin:gridColumn  header="住院金额"    dataIndex="aae607" width="80"/>
   <odin:gridColumn  header="住院出院小结"    dataIndex="aae606" width="80" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>

<script>
	Ext.onReady(function(){	
	 var nowDate=new Date();
	 var abc=nowDate.format("Y-m-d");
	 document.all.aae030.value=abc;	
	 var year=abc.substring(0,4);
	 var m=Number(abc.substr(5,2))+1; 
	 document.all.aae031.value=new Date(year,m,0).format("Y-m-d");	 	 
	 document.all.aac001.value='<%=request.getParameter("aac001")%>';		
	 var c= document.all.aac001.value;
	 if(c!="null"&&c!=""){
	    queryInfo();
	 }else{
	    
	 }	  
	});
</script>	
</odin:base>
</body>
</html>
<tags:SysParam/>



