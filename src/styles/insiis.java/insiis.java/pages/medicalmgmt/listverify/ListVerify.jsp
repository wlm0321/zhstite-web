<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>诊疗维护</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ListVerify.js"></script>
 
<table width="98%" >
<tr><td>
<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>
     <td colspan="2">
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake010bg" label="变更日期"  onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
		           </tr>			
		        </table>
			 </td>
		 <odin:textEdit property="seke039" label="拼音简码" />  
	 	 <odin:textEdit property="seke040" label="五笔简码"/> 
   </tr>
   <tr> 
     
	 <odin:select property="ake003" label="目录类别" codeType="ake003" />    
	  <odin:select property="aae016" label="审核状态" codeType="aae016" value="0" filter=" aaa102 !='3' " />    
   <td colspan="3"></td>		     		
      <td align="left"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>

   </tr> 
  	
</table>
</odin:groupBox>
</td>
</tr>
</table>
	<table>
			<tr>
				<td width="770" height="111"   >
				<div id="gridDiv_grid1"></div>
				</td>
			</tr>
		</table>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/listverify/SaveAction.do?method=save" method="post">
  <odin:hidden  property="flag"/>
<odin:window id="window" width="750" height="350" title="药品明细" src="/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info.jsp"></odin:window>
<odin:gridSelectColJs name="aka063" codeType="AKA063"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake004" codeType="AKE004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake003" codeType="ake003"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke001" codeType="EKE001"></odin:gridSelectColJs>
<odin:editgrid property="grid1"    bbarId="pagetoolbar"  title="目录审核明细"  rowDbClick="dodbClick"  width="785" height="375" applyTo="gridDiv_grid1" autoFill="false"  pageSize="20"  forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
	   <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae016" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="ake001" />
	  <odin:gridDataCol name="eke013" />
	   <odin:gridDataCol name="aaz308" />
	    <odin:gridDataCol name="ake002" />
	  <odin:gridDataCol name="eke039" />
	  <odin:gridDataCol name="eke040" />
	  <odin:gridDataCol name="aka063" />
	  <odin:gridDataCol name="aka070" />
	  <odin:gridDataCol name="aka074" />
	  <odin:gridDataCol name="aka052" />
	  <odin:gridDataCol name="aka068" />
	  <odin:gridDataCol name="ake004" />
	  <odin:gridDataCol name="eke001" />
	  <odin:gridDataCol name="aae100" />
	   <odin:gridDataCol name="ake003" />
	  <odin:gridDataCol name="eke003" />
	  <odin:gridDataCol name="eke004" />
	  <odin:gridDataCol name="eke005" />
	  <odin:gridDataCol name="aae011" />
	  <odin:gridDataCol name="aae036" />
	   <odin:gridDataCol name="aae014" />
	   <odin:gridDataCol name="aae015" />	
	  <odin:gridDataCol name="aaz231" />
	  <odin:gridDataCol name="aka060" />
	  <odin:gridDataCol name="aka073" />
	  <odin:gridDataCol name="aka085" />
	  <odin:gridDataCol name="aka086" />
	  <odin:gridDataCol name="aka087" />
	  <odin:gridDataCol name="aae013"  isLast="true"   />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	    <odin:gridColumn header="selectall" width="50" dataIndex="check" gridName="grid1" editor="checkbox" edited="true"/>
	     <odin:gridColumn  header="审核状态" dataIndex="aae016" codeType="aae016" editor="select"  edited="false" width="100"/>
	  <odin:gridColumn  header="药品中心编码" dataIndex="ake001" width="100"/>
	  <odin:gridColumn  header="省统一编码" dataIndex="eke013" width="100"/>
	  <odin:gridColumn  header="药品中心名称" dataIndex="ake002" width="180"/>
 <odin:gridColumn  header="12121" hidden="true" dataIndex="aaz308" width="180"/>
	  <odin:gridColumn  header="拼音简码" dataIndex="eke039" width="80"/>
	  <odin:gridColumn  header="五笔助记码" dataIndex="eke040" width="80"/>  
	    <odin:gridColumn  header="目录类别" dataIndex="ake003" codeType="ake003" editor="select" width="60"/>
	  <odin:gridColumn  header="收费类别" dataIndex="aka063" codeType="AKA063" editor="select" width="60"/>
	  <odin:gridColumn  header="生效时间" dataIndex="aae030" width="80"/>
	  <odin:gridColumn  header="失效时间" dataIndex="aae031" width="80"/>
	  <odin:gridColumn  header="剂型" dataIndex="aka070" width="60"/>
	  <odin:gridColumn  header="规格" dataIndex="aka074" width="60"/>
	  <odin:gridColumn  header="单位" dataIndex="aka052" width="60"/>
	  <odin:gridColumn  header="标准价格" dataIndex="aka068" width="60"/>
	  <odin:gridColumn  header="生产地类别" dataIndex="ake004" codeType="AKE004"  edited="false"  editor="select" width="60"/>
	  <odin:gridColumn  header="药品产地" dataIndex="eke001" codeType="EKE001" hidden="true"  edited="false"   editor="select" width="60"/>
	  <odin:gridColumn  header="状态" dataIndex="aae100" codeType="AAE100"  edited="false"  editor="select" width="60"/>
	  <odin:gridColumn  header="用法" dataIndex="eke003" hidden="true" width="60"/>
	  <odin:gridColumn  header="使用频次" dataIndex="eke004"  hidden="true"  width="60"/> 
	  <odin:gridColumn  header="批准文号" dataIndex="eke005"  hidden="true"  width="60"/>
	  <odin:gridColumn  header="经办人" dataIndex="aae011" width="60"/>
	  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="100"/>
	   <odin:gridColumn  header="审核人" dataIndex="aae014" width="60"/>
	  <odin:gridColumn  header="审核时间" dataIndex="aae015" width="80"/>
	  <odin:gridColumn  header="社保目录ID" hidden="true" dataIndex="aaz231" width="60"/>
	  <odin:gridColumn  header="除外内容" hidden="true" dataIndex="aka060" width="60"/>
	  <odin:gridColumn  header="计价单位" hidden="true" dataIndex="aka073" width="60"/>
	  <odin:gridColumn  header="一级物价" hidden="true" dataIndex="aka085" width="60"/>
	  <odin:gridColumn  header="二级物价" hidden="true" dataIndex="aka086" width="60"/>
	  <odin:gridColumn  header="三级物价" hidden="true" dataIndex="aka087" width="60"/>
	  <odin:gridColumn  header="备注" dataIndex="aae013" width="60" isLast="true"/>
</odin:gridColumnModel>	
<odin:gridJsonData>
	{
		data:[]
	}
</odin:gridJsonData>			
</odin:editgrid>
</odin:form>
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
    <td width="40"><odin:button property="shbtg" text="审核不通过" handler ="saveNo" /></td> 
   </tr>
</table> 
</odin:base>
</body>
</html>

