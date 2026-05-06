<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医疗费用拨付单打印</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="FeeForServicePrint.js"></script>
<script type="text/javascript" src="updateprintStub.js"></script>
</head>
<body>
<odin:base> 
<br><table><tr><td height="8"></td></tr></table>
<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="S" alt="true"  fn="printInfo" ></odin:keyMapItem>	
	<odin:keyMapItem key="Q" alt="true"  fn="queryInfo"  isLast="true"></odin:keyMapItem>	
</odin:keyMap>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />		    
	 <odin:buttonForToolBar text="打印状态变更(<U>s</U>)" handler="printInfo" iconCls="iconToolBarBtnSave"/>			
	 <odin:buttonForToolBar text="查询(<U>q</U>)" handler="queryInfo" iconCls="iconToolBarBtnQuery" isLast="true"/>			
</odin:toolBar>

<tags:BasicMedDuKaInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SaveprintAction.do?method=saveprint" method="post">
<div id="basicinfo">
 <table cellspacing="4">

 	<tr >	
 		<odin:dateEdit property="aae030" label="结算开始时间" format="Y-m-d" size="15" onkeydown="doTab1(this)"  onchange="time(this)"  />
 		<odin:dateEdit property="aae031" label="结算结束时间" format="Y-m-d" size="15"   /> 
        <odin:select property="eae020" codeType="EAE020" label="险种类型" filter=" aaa102 in('20','24','27','25')" size="15"/> 
 	</tr> 
 	<tr>
 	    <odin:select property="aka078" label="业务类型" data="['1','门诊'],['2','住院'],['3','规定病'],['4','家庭病床']" size="15"/>
        <odin:select property="aae145" codeType="aae145" label="支付方式"  size="15"/> 
        <odin:select property="aae013" label="打印状态"  size="15" data="['0','未打印'],['1','已打印']" /> 
 	</tr>		
 	<tr>
 	 <odin:hidden property="aac001" /> 	
 	 <odin:hidden property="aaz308" />
 	 <odin:hidden property="aae283" />
 	 <odin:hidden property="aaz216" /> 	 
 	 <odin:hidden property="aac004" />
 	 <odin:hidden property="aae135" />
 	 <odin:hidden property="aac003" /> 	
 	 <odin:hidden property="eac001" /> 	
 	 <odin:hidden property="akc021" />
 	 </tr> 	
</table>
 </div>
<odin:groupBoxNew contentEl="basicinfo" property="mygroupBox" title="查询信息" collapsible="true"/>


<odin:gridSelectColJs name="aka078" codeType="aka078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>
<odin:editgrid property="grid1List" bbarId="pageToolBar"  autoFill="false" title="拨付单结算打印信息"   url="/common/pageQueryAction.do?method=query" pageSize="50" width="768" height="320" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aka077" />
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="eae020" />
  <odin:gridDataCol name="flag" />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="aae283" />
  
  <odin:gridDataCol name="costlist" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="akc194" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
    
  <odin:gridDataCol name="akc264" />
  <odin:gridDataCol name="elc007" />  
  <odin:gridDataCol name="ake029" />  
  <odin:gridDataCol name="ekb066" />  
  <odin:gridDataCol name="ekb065" />  
  <odin:gridDataCol name="aka078" />  
  <odin:gridDataCol name="aae145" isLast="true"/>  
</odin:gridJsonDataModel>
<odin:gridColumnModel >
  <odin:gridRowNumColumn />
  <odin:gridColumn header="选择" width="30" dataIndex="check" gridName="grid1List" header="selectall" editor="checkbox" edited="true"/>
   <odin:gridColumn header="结算状态" dataIndex="aka077" width="70" codeType="aka078" editor="select" edited="false" />	 
  <odin:gridColumn  header="事件号" dataIndex="aaz308" width="80" hidden="true"/>	 
  <odin:gridColumn  header="险种" dataIndex="eae020" width="80" hidden="true"/>
  <odin:gridColumn  header="打印情况" dataIndex="flag" width="80" />
  
  <odin:gridColumn  header="打印标志" dataIndex="aae013" width="80" hidden="true"/>
  <odin:gridColumn  header="结算号" dataIndex="aaz216" width="80" hidden="true"/>
  <odin:gridColumn  header="序号"   dataIndex="aae283" width="80" hidden="true"/>
  
  <odin:gridColumn  header="拨付单"  dataIndex="costlist" renderer="costList"   width="50"/>
  <odin:gridColumn  header="姓名"    dataIndex="aac003" width="60"/>
  <odin:gridColumn  header="保险号"  dataIndex="eac001" width="85"/>
  <odin:gridColumn  header="身份证"  dataIndex="aae135" width="150"/>
  <odin:gridColumn  header="结算时间"  dataIndex="akc194" width="150"/>
  <odin:gridColumn  header="开始时间"  dataIndex="aae030" width="75"/>
  <odin:gridColumn  header="结束时间"  dataIndex="aae031" width="75"/>
  
  <odin:gridColumn  header="总费用"   dataIndex="akc264"  width="75"/>
  <odin:gridColumn  header="社保支付"  dataIndex="elc007" width="75"/>
  <odin:gridColumn  header="补充支付"  dataIndex="ake029" width="75"/>
  <odin:gridColumn  header="自费现金"  dataIndex="ekb066" width="75"/>
  <odin:gridColumn  header="自负现金"  dataIndex="ekb065" width="75"/>
  <odin:gridColumn  header="业务类型"  dataIndex="aka078"  width="75" codeType="aka078" editor="select" edited="false"/>
  <odin:gridColumn  header="支付方式"  dataIndex="aae145" width="75" codeType="aae145" editor="select" edited="false" isLast="true"/>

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
	 var nowDate=new Date();
	 var abc=nowDate.format("Y-m-d");
	 var year=abc.substring(0,4);
	 var m=Number(abc.substr(5,2));
	 document.all.aae030.value=new Date(year,m-1,1).format("Y-m-d"); 
	 document.all.aae031.value=new Date(year,m-0,0).format("Y-m-d");	
	 //odin.setSelectValue('aae145','21');
	 odin.setSelectValue('aka078','2'); 	
	 odin.setSelectValue('aae013','0');  
	});
</script>	
</odin:base>
</body>
</html>
<tags:SysParam/>



