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
</head>
<odin:MDParam></odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src="verifymedlistmodify.js"></script>
<script type="text/javascript" src="saveToDateStub.js"></script>
<body>
<odin:base> 
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="查询条件">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		    <odin:tabLayOut />
		   <tr>
		              <td colspan="2">
							<table>
								<tr>
								 
									<odin:select property="aae044" hideTrigger="true"
										displayField="value" minChars="2" onchange="getInfo"  onblur="oncle(this)"
										url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
										editor="true" tpl="odin.showValueAndFilterCodeFtl" size="15"
										 label="申请医院">
									</odin:select>
									<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
								</tr>
							</table>
							</td>
		        <odin:select property="ake003" codeType="ake003" label="目录类别"  colspan="2"  size="10"/>
	
		    	<odin:select property="saka063" label="费用类别" codeType="AKA063"  filter=" aaa102 not in(400)"   size="8" colspan="2"/> 
		    	<odin:select property="yxbz" label="状态"  data="['1','有效'],['2','无效']"  value="1"  size="8" colspan="2"/>   
        
		   </tr> 
		      <odin:textEdit property="ake001" label="中心编码" size="14" colspan="2"> </odin:textEdit>
		   
		       <odin:textEdit property="ake002" label="中心名称" size="14" colspan="2"> </odin:textEdit>
		            <odin:textEdit property="ake005" label="医院编码" size="14" colspan="2"> </odin:textEdit>
	
		          <odin:textEdit property="ake006" size="14" label="医院名称" colspan="2">  </odin:textEdit>
		    
		   <tr>
 <td colspan="3">
		   
				   <table>
		           <tr>			       
		              <odin:dateEdit property="aae030_str" onkeydown="doTab(this)" onblur="doTime(this)" label="生效时间"  size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="aae030_end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="10"/>
		           </tr>			
		        </table>	
			</td>	   
		 <td colspan="4">  
		   
				   <table>
		           <tr>			       
		              <odin:dateEdit property="aae031_str" onkeydown="doTab(this)" onblur="doTime(this)" label="失效时间"  size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="aae031_end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="10"/>
		           </tr>			
		        </table>	
			</td>		
			  	
							
     
		   </tr>
		   <tr >
		   <td colspan="3">
		   
				   <table>
		           <tr>			       
		              <odin:dateEdit property="aae035_str" onkeydown="doTab(this)" onblur="doTime(this)" label="变更时间"  size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="aae035_end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="10"/>
		           </tr>			
		        </table>	
			</td>	   
		   	   <td colspan="4">
		   
				   <table>
		           <tr>			       
		              <odin:dateEdit property="aae015_str" onkeydown="doTab(this)" onblur="doTime(this)" label="审核时间"  size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="aae015_end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="10"/>
		           </tr>			
		        </table>	
			</td>	   
		      <td align="right" colspan="4"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
      
		   
		  
		
		   </tr>
		   <tr>	
		      
		<odin:hidden property="aae030"/>
        <odin:hidden property="aae031"/>
         <odin:hidden property="aaz107"/>
		   
		
		     
		    
		   </tr>
		</table>
	</odin:groupBox> 
   </td>
</tr>	
</table>	

<odin:hidden property="grid1Data" />	
<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065" codeType="aka065"></odin:gridSelectColJs>
 <odin:gridSelectColJs name="ake003" codeType="ake003"></odin:gridSelectColJs>
  <odin:gridSelectColJs name="eke001s" codeType="EKE001"></odin:gridSelectColJs>
 	<odin:toolBar property="myToolBar1">
				<odin:fill></odin:fill>
		 			<odin:buttonForToolBar text="导出EXCEL" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 				
	
		        
		</odin:toolBar>
<odin:gridWithPagingTool property="grid1"  autoFill="false" forceNoScroll="false"  rowDbClick="rowDB"   topToolBar="myToolBar1"  url="/common/pageQueryAction.do?method=query" pageSize="100" title="审核信息" width="785" height="400">
<odin:gridJsonDataModel  id="id" root="data"  totalProperty="totalCount">
   <odin:gridDataCol name="check" />
   <odin:gridDataCol name="aae044" />
   <odin:gridDataCol name="aae030" />
   <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="ake003" />
  <odin:gridDataCol name="ake002" />
  <odin:gridDataCol name="aka0701" />
  <odin:gridDataCol name="eke047" />
  <odin:gridDataCol name="eke004" />
  
  
  <odin:gridDataCol name="ake001" />  
  <odin:gridDataCol name="ake005" />  
  <odin:gridDataCol name="ake006" />  
   <odin:gridDataCol name="aka063" /> 
  <odin:gridDataCol name="aka065" />  
  <odin:gridDataCol name="aka074" />  
  <odin:gridDataCol name="aka070s" />  
  <odin:gridDataCol name="aka070" />  
  <odin:gridDataCol name="aka052" />  
   <odin:gridDataCol name="aka052s" />  
  <odin:gridDataCol name="aka068" />  
  <odin:gridDataCol name="eke001" />  
  <odin:gridDataCol name="aae011" />
  <odin:gridDataCol name="aaz278" />
  <odin:gridDataCol name="aaz308" />
<odin:gridDataCol name="aaz107" />
<odin:gridDataCol name="eke110" />
<odin:gridDataCol name="aae035" />
<odin:gridDataCol name="aae015" />
<odin:gridDataCol name="aae014" />
<odin:gridDataCol name="aka074s" />
<odin:gridDataCol name="aka068s" />
<odin:gridDataCol name="eke001s" />   
<odin:gridDataCol name="aka061s" />
<odin:gridDataCol name="aka061" />
<odin:gridDataCol name="aka041" />
<odin:gridDataCol name="aka041s" />
<odin:gridDataCol name="aka042" />
<odin:gridDataCol name="aka042s" />  
<odin:gridDataCol name="aka043" />
<odin:gridDataCol name="aae013" />
  
  
  <odin:gridDataCol name="aae036" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />

   <odin:gridColumn  header="选择" width="40" gridName="grid1" dataIndex="check" header="selectall" editor="checkbox" edited="true"/>
    <odin:gridColumn  header="类别" dataIndex="ake003" codeType="ake003" editor="select" width="40"/>
   <odin:gridColumn  header="收费等级"  dataIndex="aka065"  edited="false" codeType="aka065"  editor="select"    width="80"/> 
   <odin:gridColumn  header="中心名称" dataIndex="ake002" width="120"/>
   <odin:gridColumn  header="药品剂型" dataIndex="aka070s" width="60"/>
   <odin:gridColumn  header="限制标志" dataIndex="eke047" width="60"/>
   <odin:gridColumn  header="批次" dataIndex="eke004" width="60"/>   
    <odin:gridColumn  header="医院名称"  dataIndex="ake006" width="120"/>
    <odin:gridColumn  header="医院剂型"  dataIndex="aka070" width="60"/>
    <odin:gridColumn  header="招标通用名"  dataIndex="aka043" width="60"/>   
    <odin:gridColumn  header="医院商品名"  dataIndex="aka061" width="60" hidden="true"/> 
     <odin:gridColumn  header="招标商品名"  dataIndex="aka061s" width="60" />           
    <odin:gridColumn  header="中心规格" dataIndex="aka074s"   width="120"/>
     <odin:gridColumn  header="支付参考价" dataIndex="aka068s"   width="80"/>
    <odin:gridColumn  header="中心生产厂家" dataIndex="eke001s"  width="120"/>
	<odin:gridColumn  header="中心价格"     dataIndex="aka068s" width="80"/>
   <odin:gridColumn  header="中心单位"  dataIndex="aka052s" width="80"/>
   <odin:gridColumn  header="中心转换比"  dataIndex="aka041s" width="80"/>
    <odin:gridColumn  header="医院规格"  dataIndex="aka074" width="120"/>
    <odin:gridColumn  header="医院剂型"  dataIndex="aka070" width="80"/>
	<odin:gridColumn  header="医院价格"     dataIndex="aka068" width="80"/>
    <odin:gridColumn  header="医院转换比"  dataIndex="aka041" width="80"/>
  	<odin:gridColumn  header="医院产地"     dataIndex="eke001" width="120"/>
    <odin:gridColumn  header="医院单位"  dataIndex="aka052" width="80"/>
    <odin:gridColumn  header="定点机构" dataIndex="aae044"   width="200"/>
   	<odin:gridColumn  header="申请人"  dataIndex="aae011"   width="80"/>
  	<odin:gridColumn  header="申请时间"  dataIndex="aae127" width="80"/>  
    <odin:gridColumn  header="中心编码"  dataIndex="ake001" width="100"/>
    <odin:gridColumn  header="医院编码"  dataIndex="ake005" width="100"/>
    <odin:gridColumn  header="收费类别"  dataIndex="aka063"  edited="false" codeType="aka063"  editor="select"    width="80"/>
  
   
   
  
   
    <odin:gridColumn  header=""  dataIndex="aaz278" hidden="true" width="80"/>
    <odin:gridColumn  header=""  dataIndex="aaz308" hidden="true" width="80"/>
    <odin:gridColumn  header=""  dataIndex="aaz107" hidden="true" width="80"/>
     <odin:gridColumn  header="生效时间" dataIndex="aae030"   width="100"/>
     <odin:gridColumn  header="失效时间" dataIndex="aae031"   width="100"/>
   
     <odin:gridColumn  header="审核人"  dataIndex="aae014"    width="110" /> 
    <odin:gridColumn  header="审核时间"  dataIndex="aae015"    width="110" />
   
    <odin:gridColumn  header="变更人"  dataIndex="eke110"     width="80"/> 
     <odin:gridColumn  header="备注"  dataIndex="aae013" hidden="true"  width="110"/> 
    <odin:gridColumn  header="变更时间"  dataIndex="aae035"    width="110"  isLast="true" />
  


</odin:gridColumnModel>	
<odin:gridJsonData>
		{
       	data:[]
   	}				
</odin:gridJsonData>		
</odin:gridWithPagingTool>
		
 







<script>
Ext.onReady(function(){
	   
	      
	//    document.all.eke037.value="1";
	    
	   
	});
function oncle(obj){
 
if(obj.value==""){
document.all.aaz107.value=""; 
odin.setSelectValue("aae044","");



  }
}
</script>
</odin:base>



</body>


</html>
<tags:SysParam/>

