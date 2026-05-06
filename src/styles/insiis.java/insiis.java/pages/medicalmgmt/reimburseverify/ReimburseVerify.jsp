<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
 <title>报销审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 

<script type="text/javascript" src="findRecListInfoStub.js"></script>
<script type="text/javascript" src="queryExpMasterStub.js"></script>
<script type="text/javascript" src="ReimburseVerify.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window> 
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseverify/SaveAction.do?method=save" method="post">
<odin:hidden   property="eae020"/>
<odin:hidden   property="aaz216"/>
<odin:hidden   property="aaz218"/>
<odin:hidden   property="aaz217"/>
<odin:hidden   property="flag"/>
<odin:hidden   property="eaz003"/>
<!--<odin:hidden   property="eaz004_str"/>-->
<!--<odin:hidden   property="eaz004_end"/>-->
 

<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		   <odin:tabLayOut />
		   <tr>   
			 <tags:BasicPeopleInfoSimple />
			 <odin:textEdit property="aac003" label="姓名" /> 
			 <odin:textEdit property="aae135" label="身份证" />
			 <odin:hidden property="akc021"/>
			 
			 <odin:hidden property="biaoji"/>
		   </tr> 
		   <tr>	
		    <odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102 in('15','18','21','16','17','23','25','24')" width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="9" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="9" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	     		
		   </tr>
		    <tr>	
		    <odin:select property="eaz002" codeType="eaz002" label="审核状态" width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="eaz004_str" label="审核时间段" size="9" onchange="startDate2(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="eaz004_end" size="9" onchange="endDate2(this)" />
					</tr>		
				</table>
			</td>	     		
			
		   </tr>
		   	<odin:textEdit property="aae011id" label="经办人工号"/> 
			<odin:textEdit property="eaz003id" label="审核人工号"/>
			<td align="center" colspan="2"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
		   <tr>
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	
 
		           
<odin:gridSelectColJs name="aae011" codeType="AAE011"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz003" codeType="AAE011"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae014" codeType="AAE011"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae018" codeType="AAE011"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>	

<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz050" codeType="EAZ050"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
		<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
<odin:buttonForToolBar text="无银行信息的导出" handler="exp" />
<odin:buttonForToolBar text="" isLast="true" />
</odin:toolBar>
<odin:editgrid property="grid1" width="768" height="360" topBarId="myToolBar" autoFill="false" title="报销费用信息"  rowDbClick="getOpsenoInfo">
  <odin:gridJsonDataModel>
  	<odin:gridDataCol name="check"/>
  	<odin:gridDataCol name="eac001" />
  	<odin:gridDataCol name="aac003" />  
  	<odin:gridDataCol name="aka130" /> 
  	<odin:gridDataCol name="aaz216" />
   	<odin:gridDataCol name="aaz217" />
  	<odin:gridDataCol name="aaz218" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="ekc005" />
  	<odin:gridDataCol name="eke060" />
  	<odin:gridDataCol name="aae030"/>
  	<odin:gridDataCol name="aae031" />
   	<odin:gridDataCol name="aab004" />
  	<odin:gridDataCol name="akc253" />
   	<odin:gridDataCol name="akb081" />
  	<odin:gridDataCol name="akc264" />
  	<odin:gridDataCol name="aaz216" />
  	<odin:gridDataCol name="aae283" />
  	<odin:gridDataCol name="opseno" />
	<odin:gridDataCol name="sbzj" />
	<odin:gridDataCol name="aae008" />
	<odin:gridDataCol name="aae009" />
	<odin:gridDataCol name="aae010" />
	<odin:gridDataCol name="eaz050" />
	<odin:gridDataCol name="aae011" />
	<odin:gridDataCol name="aae036" />
	<odin:gridDataCol name="eaz003" />
	<odin:gridDataCol name="eaz004" />
	<odin:gridDataCol name="aae014" />
	<odin:gridDataCol name="aae015" />
	<odin:gridDataCol name="aae018" />
	<odin:gridDataCol name="dbbx" />
	<odin:gridDataCol name="eke133" />
	<odin:gridDataCol name="eke134" />
	<odin:gridDataCol name="ake029" />
	<odin:gridDataCol name="bcdb" />
	<odin:gridDataCol name="akb067" />
	<odin:gridDataCol name="eke045" />
	<odin:gridDataCol name="eke046" />
	<odin:gridDataCol name="eke048" />
	<odin:gridDataCol name="eaz004" />
	<odin:gridDataCol name="eaz003" />
	<odin:gridDataCol name="sbzj2" />
	<odin:gridDataCol name="bcdb2" />
	<odin:gridDataCol name="hjbx2" />
	<odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="elc007" type="float" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
  	<odin:gridColumn header="选择" width="50"   header="selectall"  gridName="grid1"  dataIndex="check"  editor="checkbox" edited="true"/>
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="60"/>
  	<odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
  	
  	<odin:gridColumn  header="支付方式" dataIndex="aae145"  width="80" codeType="AAE145" editor="select" edited="false"/>
  	
  	<odin:gridColumn  header="银行" dataIndex="aae008" width="80" codeType="AAE008" editor="select" edited="false"/>
	<odin:gridColumn  header="银行账户名称" dataIndex="aae009" width="80" />
	<odin:gridColumn  header="银行账户" dataIndex="aae010" width="140" />
	<odin:gridColumn  header="银行账户类型" dataIndex="eaz050" width="80" codeType="EAZ050" editor="select" edited="false"/>
	
	<odin:gridColumn  header="社保支付列" dataIndex="sbzj2"    width="80" />
	<odin:gridColumn  header="补充大病列" dataIndex="bcdb2" width="70" />
	<odin:gridColumn  header="合计报销列" dataIndex="hjbx2" width="70" />
	<odin:gridColumn  header="审核时间" dataIndex="eaz004" width="80"  edited="false"/>
	<odin:gridColumn  header="审核人" dataIndex="eaz003" width="80"  edited="false"/>
	
  	<odin:gridColumn  header="业务类型" dataIndex="aka130" editor="select" edited="false" width="80"/>
  	<odin:gridColumn  header="结算流水号" hidden="false" dataIndex="aaz216" width="80"/>
   	<odin:gridColumn  header="医疗机构id"  hidden="true"  dataIndex="aaz217" width="80"/>
 	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="120"/>
  	<odin:gridColumn  header="疾病名称" dataIndex="ekc005" width="80"/>
  	<odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select" edited="false" width="70"/>
    <odin:gridColumn  header="待遇类别" dataIndex="akc021" editor="select" edited="false" width="100"/>
    <odin:gridColumn  header="单位" dataIndex="aab004"   edited="false" width="170"/>
    
    <odin:gridColumn  header="结算时间"  dataIndex="ake010" width="80"/>
    
  	<odin:gridColumn  header="就诊开始时间"  dataIndex="aae030" width="80"/>
  	<odin:gridColumn  header="就诊结束时间"  dataIndex="aae031" width="80"/>
  	<odin:gridColumn  header="总费用"  dataIndex="akc264" width="80"/>
  	<odin:gridColumn  header="乙类自负"  dataIndex="eke060" width="80"/>
  	<odin:gridColumn  header="自费费用"  dataIndex="akc253" width="80"/>
  	<odin:gridColumn  header="可报费用"  dataIndex="akb081" width="80"/>
  	<odin:gridColumn  hidden="true" header="人员医疗结算ID" dataIndex="aaz216"/>
   	<odin:gridColumn  hidden="true" header="人员医疗就诊ID" dataIndex="aaz218"/>
  	<odin:gridColumn  hidden="true" header="结算次序号" dataIndex="aae283"/>
  	<odin:gridColumn  hidden="true" header="日志ID" dataIndex="opseno"/>
   	<odin:gridColumn  header="现金支付" dataIndex="akb067"    width="80" />
   	<odin:gridColumn  header="社保支付" dataIndex="sbzj"    width="80" />
   	<odin:gridColumn  header="补充支付" dataIndex="ake029"   width="80"/>
   	<odin:gridColumn  header="大病保险" width="80" dataIndex="dbbx" />
   	<odin:gridColumn  header="普通大病保险" width="80" dataIndex="eke133" />
   	<odin:gridColumn  header="备案大病保险" width="80" dataIndex="eke134" />
   	<odin:gridColumn  header="残疾基金" dataIndex="eke048"   width="80" />
   	<odin:gridColumn  header="民政救助" dataIndex="eke045"   width="80" />
   	<odin:gridColumn  header="民政优抚" dataIndex="eke046"   width="80" />
   	<odin:gridColumn  header="补充大病" dataIndex="bcdb" width="70" />
	<odin:gridColumn  header="报销金额" dataIndex="elc007"  hidden="true" width="80" />
	<odin:gridColumn  header="经办人" dataIndex="aae011" editor="select" edited="false" width="80" />
	<odin:gridColumn  header="经办时间" dataIndex="aae036" editor="text" edited="false" width="120" />
	<odin:gridColumn  header="审核人" dataIndex="eaz003" editor="select" edited="false" width="80" />
	<odin:gridColumn  header="审核时间" dataIndex="eaz004" editor="text" edited="false" width="120" />
	<odin:gridColumn  header="复核人" dataIndex="aae014" editor="select" edited="false" width="80" />
	<odin:gridColumn  header="复核时间" dataIndex="aae015" editor="text" edited="false" width="120" />
	<odin:gridColumn  header="会审人" dataIndex="aae018" editor="select" edited="false" width="80" hidden="true" isLast="true"/>
	</odin:gridColumnModel>
<odin:gridJsonData>
		{
       	data:[]
   	}				
</odin:gridJsonData>		
</odin:editgrid>

		
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"></td>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
	});
</script>
<script>
	Ext.onReady(function(){
		odin.setSelectValue("eaz002","0");	
	});
</script>
  <script>
	Ext.onReady(function(){
	 	var filter = "";
	
       if(MDParam.param1=="0"){
         filter="aaa102 in('12','13','15','18','21' ,'23','26','31','32','17','27','28' )";
       }   if(MDParam.param1=="1" ){
         	filter=" aaa102 in('12','15','21', '23','22','24','27' ,'28'  ,'29' )";  
       }
       if(MDParam.param1=="2" ){
        	filter=" aaa102 in('12','21', '32' )";
       }
       odin.loadDataForSelectStore('aka130','AKA130',null,filter);	
	});
</script>	
</odin:base>
</body>
</html>

