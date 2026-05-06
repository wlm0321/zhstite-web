<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保目录管理审核</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="verifymedlist.js"></script>
<script type="text/javascript" src="queryListStub.js"></script>
<script type="text/javascript" src="saveToAllStub.js"></script>
</head>
<body>
<odin:base> 
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/verifymedlist/SaveAction.do?method=save" method="post">
<odin:hidden property="flag"/>
<odin:hidden property="flag1"/>
<odin:hidden property="eke037"/>

<odin:hidden property="aae030"/>
<odin:hidden property="aae031"/>
<odin:hidden property="aae013"/>
<odin:hidden property="aaz107"/>

<odin:hidden property="aaz107all"/>
<odin:hidden property="aae127_strall"/>
<odin:hidden property="aae127_endall"/>
<odin:hidden property="aae016all"/>
<odin:hidden property="ake003all"/>
<odin:hidden property="akb023all"/>
 
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
		   	<tr>
		    	<td colspan="3">
					<table>
						<tr>
							<td width="18"></td>
								<odin:select property="aae044" hideTrigger="true"
										displayField="value" minChars="2" onchange="getInfo"  onblur="oncle(this)"
										url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
										editor="true" tpl="odin.showValueAndFilterCodeFtl" size="40"
										 label="医院">
								</odin:select>
								<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
						</tr>
					</table>
				</td>
	           	<td colspan="3">
					<table>
		           		<tr>			       
		              		<odin:dateEdit property="aae127_str" onkeydown="doTab(this)" onblur="doTime(this)" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;申请时间"  size="12"  />
		              		<td nowrap>—</td>
		              		<odin:dateEdit property="aae127_end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="12"/>
		           		</tr>			
		        	</table>	
				</td>
		   	</tr>
		   	<tr>
				<odin:textEdit property="ake001" label="中心编码" size="21" />  
				<odin:textEdit property="ake002" label="中心名称" size="21" />
				<odin:select property="ake003" codeType="ake003" label="&nbsp;&nbsp;&nbsp;目录类别"  colspan="2"  size="17"/>
			</tr>
			<tr>	
				<odin:textEdit property="ake005" label="医院编码" size="21" />  
				<odin:textEdit property="ake006" label="医院名称" size="21" />	
				<odin:select property="aae016" codeType="AAE016" label="审核状态" filter="aaa102 in('0','1','2')"  value="0" colspan="2" size="17"/> 
			</tr>
		   	<tr>
		 		<odin:select property="akb023" label="定点机构类别" codeType="AKB023" size="18" colspan="1" /> 
		    	<td align="right" colspan="1"><odin:button text="查询" handler ="query" /></td>		    					   		
			</tr>
		</table>
	 </odin:groupBox>
   </td>
</tr>
</table>


<odin:gridSelectColJs name="aka065" codeType="aka065"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke037" codeType="eke037"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake003" codeType="ake003"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke001s" codeType="EKE001"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar1">
   <odin:fill></odin:fill> 
   <odin:buttonForToolBar text="导出明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
</odin:toolBar>	
<odin:editgrid  property="grid1" autoFill="false" topBarId="myToolBar1" bbarId="pagetoolbar"  title="审核信息"   
     url="/common/pageQueryAction.do?method=query"  pageSize="100" width="785" height="400"  >
<odin:gridJsonDataModel  >
   <odin:gridDataCol name="check" />
   <odin:gridDataCol name="aae044" />
  <odin:gridDataCol name="ake003" /> 
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="ake002" />
  <odin:gridDataCol name="ake001" />  
  <odin:gridDataCol name="ake005" />  
  <odin:gridDataCol name="ake006" />  
  <odin:gridDataCol name="aka065" />  
  <odin:gridDataCol name="aka074" />  
  <odin:gridDataCol name="aka0701" />  
  <odin:gridDataCol name="aka052" />  
  <odin:gridDataCol name="aka068" />  
  <odin:gridDataCol name="eke001" />  
  <odin:gridDataCol name="eke037" />  
  <odin:gridDataCol name="aae127"/>
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aaz278" />
  <odin:gridDataCol name="aaz308" />
    <odin:gridDataCol name="aaz107" />
    <odin:gridDataCol name="eke047" />
   <odin:gridDataCol name="eke004" />
   <odin:gridDataCol name="aka070" />
   <odin:gridDataCol name="aka074s" />
    <odin:gridDataCol name="aka068s" />
     <odin:gridDataCol name="eke001s" />
  
  
  
  <odin:gridDataCol name="aae036" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />

   	<odin:gridColumn  header="选择" width="40" gridName="grid1" dataIndex="check" header="selectall" editor="checkbox" edited="true"/>
  	<odin:gridColumn  header="收费等级"  dataIndex="aka065"  edited="false" codeType="aka065"  editor="select"    width="80"/>
   	<odin:gridColumn  header="中心编码"  dataIndex="ake001" width="120"/>
   	<odin:gridColumn  header="中心名称" dataIndex="ake002" width="120"/>
  	<odin:gridColumn  header="医院名称"  dataIndex="ake006" width="120"/>
  	<odin:gridColumn  header="备注"  dataIndex="aae013" edited="true" editor="text" width="120"/>
	<odin:gridColumn  header="医院价格"     dataIndex="aka068" width="80"/>
  	<odin:gridColumn  header="医院单位"  dataIndex="aka052" width="80"/>
    <odin:gridColumn  header="定点机构" dataIndex="aae044"   width="200"/>
    <odin:gridColumn  header="医院规格"  dataIndex="aka074" width="120"/>
  	<odin:gridColumn  header="医院产地"     dataIndex="eke001" width="120"/>
   	<odin:gridColumn  header="中心剂型"  dataIndex="aka0701" width="60"/>
    <odin:gridColumn  header="限制标记" dataIndex="eke047" width="60"/>
    <odin:gridColumn  header="批次" dataIndex="eke004" width="35"/>
    <odin:gridColumn  header="医院剂型"  dataIndex="aka070" width="80"/>
    <odin:gridColumn  header="中心规格" dataIndex="aka074s"   width="120"/>
    <odin:gridColumn  header="支付参考价" dataIndex="aka068s"   width="80"/>
    <odin:gridColumn  header="中心生产厂家" dataIndex="eke001s" codeType="EKE001" editor="select" width="120"/>
   	<odin:gridColumn  header="类别" dataIndex="ake003" codeType="ake003" editor="select" width="40"/>
 
   	<odin:gridColumn  header="申请人"  dataIndex="aae011"   width="80"/>
   	<odin:gridColumn  header="医院编码"  dataIndex="ake005" width="100"/>
  	<odin:gridColumn  header="申请时间"  dataIndex="aae127" width="80"/>
  	<odin:gridColumn  header="申请类型"  dataIndex="eke037"  edited="false" codeType="eke037" editor="select" width="80"/> 
 
  	<odin:gridColumn  header=""  dataIndex="aaz278" hidden="true" width="80"/>
   	<odin:gridColumn  header=""  dataIndex="aaz308" hidden="true" width="80"/>
    <odin:gridColumn  header=""  dataIndex="aaz107" hidden="true" width="80"/>
  
    
  	<odin:gridColumn  header="经办时间"  dataIndex="aae036" hidden="true"  width="110" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>    
        {
	        data:[]       
	    }
</odin:gridJsonData>	
</odin:editgrid>
		
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="40"><odin:button property="plshtg" text="批量审核通过" handler ="saveall" /></td>   
    <td></td>
    <td width="400"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button property="shsj" text="时间变更" handler ="sjbg" /></td>
    
    <td width="40"><odin:button property="shtg" text="审核通过" handler ="save" /></td>   
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="update" /></td> 
   </tr>
</table> 
</odin:form>


<script>
Ext.onReady(function(){
	   
	    document.all.eke037.value="1";
	    
	});

</script>
	<script>
Ext.onReady(function(){	
		var date=SysParam.sysdate;
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
		 document.all.aae127_str.value=sysdate;
 
	 
	});
	function oncle(obj){
 
if(obj.value==""){
document.all.aaz107.value=""; 
document.all.aaz107all.value=""; 
 
document.all.aaz107all.value=""; 
odin.setSelectValue("aae044","");



  }
}
</script>
</odin:base>



</body>


</html>
<tags:SysParam/>

