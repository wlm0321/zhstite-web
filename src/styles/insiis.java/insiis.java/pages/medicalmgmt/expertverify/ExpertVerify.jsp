<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<script type="text/javascript" src="expertVerifyStub.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="ExpertVerify.js"></script>
<script type="text/javascript" src="queryItemInfoStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/expertverify/SaveAction.do?method=save" method="post">
<odin:hidden property="aaz107"/>
<odin:hidden property="aaz216"/>
<odin:hidden property="flag"/>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="doSave"></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true" fn="getInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%">
<tr>
  <td>
	<odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
			   <tr>
			     <td></td>
			     <odin:select property="akb020" codeType="AKB020" label="医疗机构" />
			     <td align="center">
			        <table>
			          <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="10" onkeydown="doTab(this)" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="10" onkeydown="doTab(this)" onblur="doAae031(this)"/>
					  </tr>
			        </table>
			     </td>
			     <td></td>
			     <odin:select property="eaz0081" label="认定标志" codeType="EAZ008" size="17"/>
			     <td><odin:button text="查询(<U>Q</U>)" handler ="getInfo"/></td>
			   </tr>			   
			</table>
		</odin:groupBox>
   </td>
</tr>	
</table>
		<odin:hidden property="ake010"/>
		<odin:hidden property="eaz008"/>
		<odin:hidden property="eaz009"/>
		<odin:hidden property="eaz011"/>
		<odin:hidden property="ekz003"/>
		<odin:gridSelectColJs name="eaz008" codeType="EAZ008"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akb020" codeType="AKB020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eaz012" codeType="EKZ037" ></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>			
		<odin:editgrid  property="grid" width="768" height="200" autoFill="false" title="非常规病人申请记录" counting="true" grouping="true" groupCol="费用分组" collapsible="false" rowDbClick="doDbClick">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="ake010"/>
		  <odin:gridDataCol name="ekz003"/>
		  <odin:gridDataCol name="aaz216"/>
		  <odin:gridDataCol name="eaz008"/>
		  <odin:gridDataCol name="eaz009"/>
		  <odin:gridDataCol name="eaz011"/>   
		  <odin:gridDataCol name="eaz012"/>
		  <odin:gridDataCol name="akb020" />
		  <odin:gridDataCol name="eac001"/>
		  <odin:gridDataCol name="aac003"/>
		  <odin:gridDataCol name="aac004"/>
		  <odin:gridDataCol name="akc021"/>
		  <odin:gridDataCol name="aae030"/>
		  <odin:gridDataCol name="aae031"/>
		  <odin:gridDataCol name="eke052"/> 
		  <odin:gridDataCol name="akb081" type="float" /> 
		  <odin:gridDataCol name="eke060" type="float"  />
		  <odin:gridDataCol name="ake051" type="float" /> 
		  <odin:gridDataCol name="ake039" type="float" />
		  <odin:gridDataCol name="eke074" type="float" />  
		  <odin:gridDataCol name="cdefy"  type="float" /> 
		  <odin:gridDataCol name="ake024"  /> 
		  <odin:gridDataCol name="费用分组" isLast="true" />
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="选择"  width="40" dataIndex="check" gridName="grid" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  dataIndex="ake010" hidden="true" width="60"/>
		  <odin:gridColumn  dataIndex="ekz003" hidden="true" width="60"/>
		  <odin:gridColumn  dataIndex="aaz216" hidden="true" width="60"/>
		  <odin:gridColumn  id="yes" header="认定标志"  dataIndex="eaz008" width="60" editor="select" edited="false" codeType="EAZ008"/>	
		  <odin:gridColumn  header="专家姓名" dataIndex="eaz009" editor="text" width="60"/>
		  <odin:gridColumn  header="专家意见" dataIndex="eaz011" editor="text" width="120"/>
		  <odin:gridColumn  header="超定额类别" dataIndex="eaz012" width="60" editor="select" codeType="EKZ037"/>
		  <odin:gridColumn  header="医疗机构"  dataIndex="akb020" width="100" editor="select" edited="false" codeType="AKB020"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="60"/>
	      <odin:gridColumn  header="姓名" dataIndex="aac003" width="60" codeType="AAC003" editor="select" edited="false"/>
	      <odin:gridColumn  header="性别" dataIndex="aac004" width="60" codeType="AAC004" editor="select" edited="false"/>
	      <odin:gridColumn  header="人员性质" dataIndex="akc021" width="60" codeType="AKC021" editor="select" edited="false"/>
		  <odin:gridColumn  header="入院日期"  dataIndex="aae030" width="60"/>
		  <odin:gridColumn  header="出院日期"  dataIndex="aae031" width="60"/>
		  <odin:gridColumn  header="住院天数"  dataIndex="eke052" width="60"/>
		  <odin:gridColumn  header="总费用"  dataIndex="akb081" countType="sum" width="60"/>
		  <odin:gridColumn  header="乙类自负"  dataIndex="eke060" countType="sum" width="60"/>
		  <odin:gridColumn  header="自费费用"  dataIndex="ake051" countType="sum" width="60"/>
		  <odin:gridColumn  header="统筹支付"  dataIndex="ake039" countType="sum" width="60"/>
		  <odin:gridColumn  header="统筹定额标准" dataIndex="eke074" width="80"/>
		  <odin:gridColumn  header="超定额费用"  dataIndex="cdefy" countType="sum" width="60"/>
		  <odin:gridColumn  header="住院诊断" dataIndex="ake024"  width="80" editor="text" edited="true"/>
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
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
		    <td width="40"><odin:button text="审核通过" property="jr" handler ="green" /></td>
		    <td width="40"><odin:button text="审核不通过" property="cx" handler ="red" /></td>
		   </tr>
		</table>

		<odin:tab id="tab" width="100%" height='215'>
		   <odin:tabModel>
		       <odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
		       <odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
		   </odin:tabModel>
		   
		   <odin:tabCont itemIndex="tab1">
		     <table><tr><td valign="top"><div id="gridDiv_grid1"></div></td></tr></table>
		   </odin:tabCont>
		   
		   <odin:tabCont itemIndex="tab2">
		     <table><tr><td valign="top"><div id="gridDiv_grid2"></div></td></tr></table>
		   </odin:tabCont>   
		</odin:tab>
 
 		<odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aka075" codeType="aka075"></odin:gridSelectColJs>
		<odin:editgrid property="grid2" autoFill="false" width="768" height="185" applyTo="gridDiv_grid1">
		<odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="akb020" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />   
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="akc269" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="akb020" dataIndex="akb020" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="number" width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="akc269" codeType="akc269" editor="select" width="60" />
		  <odin:gridEditColumn  header="扣除类别"  dataIndex="aka075" codeType="aka075" edited="false" editor="select" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
						{
					        data:[]
					    }
		</odin:gridJsonData>		
		</odin:editgrid>

		<odin:editgrid property="grid3"  width="768" height="185" applyTo="gridDiv_grid2">
		  <odin:gridDataModel>
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="akb020" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />   
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="akc269" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridDataModel>
		<odin:gridColumnModel>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" width="40" hidden="true"/>
		  <odin:gridColumn  header="akb020" dataIndex="akb020" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" width="40" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" width="40" hidden="true"/>
		  <odin:gridColumn  id="yfes" header="明细序号"  dataIndex="eke057" width="60"/>
		  <odin:gridColumn  header="项目编码" dataIndex="ake001" width="60"/>
		  <odin:gridColumn  header="项目名称" dataIndex="ake002" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="40"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="40"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="40"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="40"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="number" width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="akc269" codeType="akc269" editor="select" width="60" />
		  <odin:gridEditColumn  header="扣除类别"  dataIndex="aka075" codeType="aka075" edited="false" editor="select" width="60" isLast="true"/>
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
    <td width="40"></td>
    <td width="40"><odin:button text="保存(<U>S</U>)" handler ="doSave" /></td>
   </tr>
</table> 

</odin:form>
<script>
	Ext.onReady(function(){
    	var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		document.all.ake010_end.value=sysdate;
		odin.setSelectValue("eaz0081","0");
	});
</script>
</odin:base>
</body>
</html>

