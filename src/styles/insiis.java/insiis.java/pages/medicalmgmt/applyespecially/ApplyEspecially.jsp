<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>非常规病人申请审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="ApplyEspecially.js"></script>
<script type="text/javascript" src="saveStub.js"></script>
<script type="text/javascript" src="queryInfoMsgStub.js"></script>
</head>
<body>
<odin:base>
<tags:BasicExcelReadAndExp/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/applyespeciallyverify/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="printflag"/>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="getApplyInfo1"></odin:keyMapItem>
	<odin:keyMapItem key="P" alt="true" fn="print" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<table width="98%" >
<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			   	 <tags:BasicPeopleInfoSimple inputWidth="160"/>
			     <td>
			        <table>
			          <tr>
			          <odin:dateEdit property="ake010_str" label="时间段" size="9" onkeydown="doTab(this)" onblur="doTime(this)"/>
						<td nowrap>—</td>
					  <odin:dateEdit property="ake010_end" size="9" onkeydown="doTab(this)" onblur="doAae031(this)"/>
					  </tr>
			        </table>
			     </td>
			     <odin:select property="eaz002" label="审核标志" codeType="EAZ002" size="20"/>	 			   		  
			   </tr>			   			 		   
			   <tr>
			   	<odin:select property="akb020" codeType="AKB020" label="医疗机构" />
				<odin:select property="eaz006" codeType="EAZ006" label="非常规大类" value="1" />
                 <td><table>
                 	<tr>         
		                <td align="center"><odin:button text="查询(<U>Q</U>)" handler ="getApplyInfo1" /></td>
                 	</tr>
                 </table></td>
               </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>
</table>

<odin:gridSelectColJs name="eaz002" codeType="EAZ002"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akb020" codeType="AKB020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz012" codeType="EKZ037"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz006" codeType="EKZ039"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac003" codeType="AAC003"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:separator />
	<odin:buttonForToolBar text="导出" isLast="true" handler="doExpExcel" tooltip="Exce导出"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid autoFill="false"  property="grid5" topBarId="myToolBar" topBarId="myToolBar" title="住院结算信息" rowDbClick="doDbClick" counting="true" grouping="true" groupCol="费用分组" width="768" height="300" collapsible="false"  isFirstLoadData="false" >
<odin:gridJsonDataModel id="EKZ003" root="data" totalProperty="totalCount">
	  <odin:gridDataCol name="check" />
	  <odin:gridDataCol name="eaz005" />
	  <odin:gridDataCol name="eaz008" />
	  <odin:gridDataCol name="ekz003" />
	  <odin:gridDataCol name="eaz002" />
	  <odin:gridDataCol name="eaz012" />
	  <odin:gridDataCol name="eaz006" />
	  <odin:gridDataCol name="akb020" />
	  <odin:gridDataCol name="eac001" />
	  <odin:gridDataCol name="aaz216" />
	  <odin:gridDataCol name="ake023" />
	  <odin:gridDataCol name="aac003" />
	  <odin:gridDataCol name="aac004" />   
	  <odin:gridDataCol name="akc021" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="eke052" type="float"/>
	  <odin:gridDataCol name="akb081" type="float"/>
	  <odin:gridDataCol name="eke060" type="float"/>
	  <odin:gridDataCol name="ake051" type="float"/>   
	  <odin:gridDataCol name="ake039" type="float"/>
	  <odin:gridDataCol name="cdefy" type="float"/>
	  <odin:gridDataCol name="ake024" />
	  <odin:gridDataCol name="费用分组" isLast="true" />
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="选择"  width="40" dataIndex="check" gridName="grid5" header="selectall" editor="checkbox" edited="true"/>
	  <odin:gridColumn  header="" dataIndex="eaz005" hidden="true" width="60"/>
	  <odin:gridColumn  header="" dataIndex="eaz008" hidden="true" width="60"/>
	  <odin:gridColumn  header="" dataIndex="ekz003" hidden="true" width="60"/>
	  <odin:gridColumn  header="审核标志"  dataIndex="eaz002" width="80" editor="select" edited="false" codeType="EAZ002" />
	  <odin:gridColumn  header="超定额类别"  dataIndex="eaz012" width="80" editor="select" codeType="EKZ037"/>
	  <odin:gridColumn  header="非常规大类"  dataIndex="eaz006" width="80" editor="select" codeType="EKZ039"/>
	  <odin:gridColumn  header="医疗机构"  dataIndex="akb020" width="100" editor="select" edited="false" codeType="AKB020"/>
	  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="80"/>
	  <odin:gridColumn  header="结算ID"  dataIndex="aaz216" width="80"/>
	  <odin:gridColumn  header="病区科室"  dataIndex="ake023" width="80"/>
	  <odin:gridColumn  header="姓名" dataIndex="aac003" width="80" codeType="AAC003" editor="select" edited="false"/>
	  <odin:gridColumn  header="性别" dataIndex="aac004" width="80" codeType="AAC004" editor="select" edited="false"/>
	  <odin:gridColumn  header="人员性质" dataIndex="akc021" width="80" codeType="AKC021" editor="select" edited="false"/>
	  <odin:gridColumn  header="住院日期" dataIndex="aae030" width="60"/>
	  <odin:gridColumn  header="出院日期"  dataIndex="aae031" width="80"/>
	  <odin:gridColumn  header="住院天数" dataIndex="eke052" width="80"/>
	  <odin:gridColumn  header="总费用"  dataIndex="akb081"  countType="sum" width="80"/>
	  <odin:gridColumn  header="乙类自负"  dataIndex="eke060"  countType="sum" width="80"/>
	  <odin:gridColumn  header="自费费用" dataIndex="ake051"  countType="sum" width="80"/>
	  <odin:gridColumn  header="统筹支付" dataIndex="ake039"  countType="sum" width="60"/>
	  <odin:gridColumn  header="统筹定额标准" dataIndex="eke074" width="80"/>
	  <odin:gridColumn  header="超定额费用"  dataIndex="cdefy"  countType="sum" width="100"/>
	  <odin:gridColumn  header="住院诊断" dataIndex="ake024" width="80" editor="text" edited="true"/>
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
    <td width="40"><odin:button text="审核通过" property="jr" handler ="green" /></td>
    <td width="40"><odin:button text="审核不通过" property="cx" handler ="red" /></td>
    <td width="40"><odin:button text="打印" handler ="print" /></td>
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
		odin.setSelectValue("eaz002","0");
	});
</script>
</odin:base>
</body>
</html>

