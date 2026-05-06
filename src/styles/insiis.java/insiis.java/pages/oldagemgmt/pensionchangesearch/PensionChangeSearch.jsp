<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<script type="text/javascript" src="PensionChangeSearch.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老人员待遇变动查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>











		
   		<odin:groupBox >
   			<table align="center" width="750">
 				<odin:tabLayOut/> 			   	
   			
     				
   				
   					<tr> 
	   			 
     			<td>	<odin:dateEdit property="eae007" label="待遇享受开始年月" format="Ym"  required="true"/> </td>
     				
     			<td>	<odin:button text="查询" handler ="search" /> </td>
     				
     			<td> 													<td>	
     				  
   					</tr>
   					
   					
   					
   					
   					
   					
   					
   					
			</table>
		</odin:groupBox>




   				
		<table width="100%">
			
			<tr>
				<td colspan="6"><div id="gridDiv_grid3"></div></td>
			</tr>
			
			
			
			
		</table>






<odin:grid property="list" applyTo="gridDiv_grid3" title="养老人员变动信息" forceNoScroll="true" width="775" height="340">
<odin:gridDataModel>
  
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name=""/>
  <odin:gridDataCol name="" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  
  <odin:gridColumn  header="新增" width="100" dataIndex="" />
  <odin:gridColumn  header="死亡" width="100" dataIndex="" />
  <odin:gridColumn  header="调资" dataIndex="" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>

























</odin:base>
</body>
</html>
<tags:SysCalControl/>

