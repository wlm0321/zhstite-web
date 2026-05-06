<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>报销复审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base> 
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimbursereverify/SaveAction.do?method=save" method="post">
 
<script type="text/javascript" src="queryExpMasterStub.js"></script>
<script type="text/javascript" src="ReimburseReverify.js"></script>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:hidden   property="aaz216"/>
<odin:hidden   property="aaz218"/>
<odin:hidden   property="aaz217"/>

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
			 <odin:hidden property="flag"/>
			 <odin:hidden property="hsflag"/>
			 <odin:hidden property="biaoji"/>
			 <odin:hidden property="aae020"/>
		   </tr> 
		   <tr>	
		    <odin:select property="aka130" codeType="aka130" label="报销类型" filter="aaa102 in('15','18','21','16','17','23','25','24')" width="145"/> 			    					
			<td colspan="3">
				<table>
					<tr>
						<odin:dateEdit property="ake010_str" label="结算时间段" size="11" onchange="startDate(this)" />
						<td nowrap>—</td>
						<odin:dateEdit property="ake010_end" size="11" onchange="endDate(this)" />
					</tr>		
				</table>
			</td>	     		
		   </tr>
		    <tr>	
		    <odin:select property="aae016" codeType="aae016" label="复审状态"   width="145"/> 			    					
			<td colspan="3">
			</td>	     		
			<td align="left" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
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
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz050" codeType="EAZ050"></odin:gridSelectColJs>	
<odin:editgrid property="grid1" width="768" height="360" autoFill="false" title="报销费用信息"  rowDbClick="getOpsenoInfo">
	<odin:gridJsonDataModel>
		<odin:gridDataCol name="check"/>
		<odin:gridDataCol name="eac001" />
		
		<odin:gridDataCol name="aae008" />
		<odin:gridDataCol name="aae009" />
		<odin:gridDataCol name="aae010" />
		<odin:gridDataCol name="eaz050" />
		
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
		<odin:gridDataCol name="eae020" />
		<odin:gridDataCol name="akc253" />
		<odin:gridDataCol name="aab004" />
		<odin:gridDataCol name="akb081" />
		<odin:gridDataCol name="akc264" />
		<odin:gridDataCol name="aaz216" />
		<odin:gridDataCol name="aae283" />
		<odin:gridDataCol name="opseno" />
		<odin:gridDataCol name="aae011" />
		<odin:gridDataCol name="eaz003" />
		<odin:gridDataCol name="aae014" />
		<odin:gridDataCol name="aae018" />
		<odin:gridDataCol name="sbzj" />
		<odin:gridDataCol name="ake029" />
		<odin:gridDataCol name="eke133" />
		<odin:gridDataCol name="akb067" />
		<odin:gridDataCol name="eke045" />
		<odin:gridDataCol name="eke046" />
		<odin:gridDataCol name="eke048" />
		<odin:gridDataCol name="sbzj2" />
		<odin:gridDataCol name="bcdb2" />
		<odin:gridDataCol name="hjbx2" />
		<odin:gridDataCol name="dbbx" />
		<odin:gridDataCol name="eke134" />
		<odin:gridDataCol name="bcdb" />
		<odin:gridDataCol name="elc007" type="float" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn />
		<odin:gridColumn header="selectall" width="50" dataIndex="check"  gridName="grid1"  editor="checkbox" edited="true"/>
		<odin:gridColumn  header="姓名" dataIndex="aac003" width="80"/>
		<odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
		<odin:gridColumn  header="银行" dataIndex="aae008" width="80" codeType="AAE008" editor="select" edited="false"/>
		<odin:gridColumn  header="银行账户名称" dataIndex="aae009" width="80" />
		<odin:gridColumn  header="银行账户" dataIndex="aae010" width="140" />
		<odin:gridColumn  header="银行账户类型" dataIndex="eaz050" width="80" codeType="EAZ050" editor="select" edited="false"/>
		<odin:gridColumn  header="社保支付列" dataIndex="sbzj2"    width="80" />
		<odin:gridColumn  header="补充大病列" dataIndex="bcdb2" width="70" />
		<odin:gridColumn  header="合计报销列" dataIndex="hjbx2" width="70" />
		<odin:gridColumn  header="险种类型" dataIndex="eae020" editor="select" edited="false" width="100"/>
		<odin:gridColumn  header="待遇类别" dataIndex="akc021" editor="select" edited="false" width="100"/>
		<odin:gridColumn  header="业务类型" dataIndex="aka130" editor="select" edited="false" width="80"/>
		<odin:gridColumn  header="结算流水号" hidden="false" dataIndex="aaz216" width="80"/>
		<odin:gridColumn  header="医疗机构id"  hidden="true"  dataIndex="aaz217" width="80"/>
		<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="80"/>
		<odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="80"/>
		<odin:gridColumn  header="单位" dataIndex="aab004"   edited="false" width="170"/>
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
		<odin:gridColumn  header="补充支付" dataIndex="ake029"   width="80" />
		<odin:gridColumn  header="大病保险" width="80" dataIndex="dbbx" />
   		<odin:gridColumn  header="普通大病保险" width="80" dataIndex="eke133" />
   		<odin:gridColumn  header="备案大病保险" width="80" dataIndex="eke134" />
		<odin:gridColumn  header="残疾基金" dataIndex="eke048"   width="80" />
		<odin:gridColumn  header="民政救助" dataIndex="eke045"   width="80" />
		<odin:gridColumn  header="民政优抚" dataIndex="eke046"   width="80" />
		<odin:gridColumn  header="补充大病" dataIndex="bcdb" width="70" />
		<odin:gridColumn  header="报销金额" dataIndex="elc007"  hidden="false"    width="80" />
		<odin:gridColumn  header="经办人" dataIndex="aae011" editor="select" edited="false"   width="80" />
		<odin:gridColumn  header="审核人" dataIndex="eaz003" editor="select" edited="false"   width="80" />
		<odin:gridColumn  header="复核人" dataIndex="aae014" editor="select" edited="false" width="80" />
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
    <td width="40"><odin:button property="shtg" text="复审通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="复审不通过" handler ="update" /></td> 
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
		odin.setSelectValue("aae016","0");	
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
        	filter=" aaa102 in('12','21', '32'    )";
       }
       odin.loadDataForSelectStore('aka130','AKA130',null,filter);	
	});
</script>	
</odin:base>
</body>
</html>

