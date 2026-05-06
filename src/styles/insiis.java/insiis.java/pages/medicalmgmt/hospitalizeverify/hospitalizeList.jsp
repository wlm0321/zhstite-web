<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>就诊费用明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="hospitalizeList.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="deductSaveStub.js"></script>
<odin:hidden property="eae020"/>
<odin:hidden property="aaz216"/>
<odin:hidden property="aae283"/>
<odin:hidden property="flag1"/>
<odin:hidden property="akc269"/>
<odin:hidden property="ekz025"/>
<odin:hidden property="flag"/>
<odin:hidden property="rownum"/>
</head>
 
<body>
 <odin:base>
  <div id="test1">
<table border="0" id="table1" align="center" width="96%"  cellpadding="0" cellspacing="0">
         <tr>
           <td colspan="3">  
		        <table>
		           <tr>			       
		              <odin:dateEdit property="ake007bg" onkeydown="doTab(this)" onblur="doTime(this)" label="费用发生日期" required="true" size="10"  />
		              <td nowrap>—</td>
		              <odin:dateEdit property="ake007ed" onkeydown="doTab(this)" onblur="doAae031(this)" required="true" size="10"/>
		           </tr>			
		        </table>		        
    </td> 
      <odin:textEdit property="ake001" label="中心目录编码" size="15"  />
      <odin:textEdit property="ake002" label="中心目录名称" size="15"  />
    </tr>
      <odin:textEdit property="ake006" label="医院目录名称" size="24" colspan="2" />
    <td></td>
	  <odin:textEdit property="ake005" label="医院目录编码" size="15" colspan="2" />
      
      
      
   </table>
</div>    
	<odin:groupBoxNew contentEl="test1" property="mygroupBox1" collapsible="true" title="查询条件" ></odin:groupBoxNew>
 
 
<odin:tab id="tab" width="98%" height="450" tabchange="beforeTabChange">
	<odin:tabModel>
		<odin:tabItem title="药品费用明细" id="tab1"></odin:tabItem>
		<odin:tabItem title="诊疗费用明细" id="tab2" isLast="true"></odin:tabItem>
	</odin:tabModel>
	<odin:tabCont itemIndex="tab1" className="tab1">
		<table>
			<tr>
				<td width="770" height="111"   >
				<div id="gridDiv_grid1"></div>
				</td>
			</tr>  
		</table>
	</odin:tabCont>
	<odin:tabCont itemIndex="tab2" className="">
		<table>
			<tr>
				<td width="800" height="100"  >
				<div id="gridDiv_grid2"></div>
				</td>
			</tr>
		</table>
	</odin:tabCont>
</odin:tab>

<odin:gridSelectColJs name="akc269" codeType="akc269"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ekz025" codeType="ekz025"></odin:gridSelectColJs>
<odin:editgrid property="grid2"    bbarId="pagetoolbar"   afteredit="deduct2"   width="950" height="420" applyTo="gridDiv_grid1" autoFill="false"  pageSize="20" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >

		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			 
			 <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="aae283" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />
		   <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="ake006" />     
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069"  />
		   <odin:gridDataCol name="ake007"  />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="akc269" />
		  <odin:gridDataCol name="ekz025" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 	 <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"  />
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		 	   <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true"/>
		  <odin:gridColumn  header="医嘱明细序号"  dataIndex="eke057" width="30" hidden="true"/>
		  <odin:gridColumn  header="中心项目编码" dataIndex="ake001" width="90"/>
		  <odin:gridColumn  header="中心项目名称" dataIndex="ake002" width="110"/>
		  <odin:gridColumn  header="医院目录编码" dataIndex="ake005" width="90"/>
		  <odin:gridColumn  header="医院目录名称" dataIndex="ake006" width="100"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		   <odin:gridColumn  header="费用发生日期"  dataIndex="ake007" width="80"/>
	
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="number" edited="true"     width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="akc269" codeType="akc269"  onSelect="doselect"   editor="select" width="80" />
		   <odin:gridColumn  header="月结算状态"   dataIndex="ekz025" codeType="EKZ025"  editor="select" edited="false" width="80"  />
		
		  <odin:gridColumn  header="扣除类别"  dataIndex="aka075" hidden="true"     isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:editgrid>
<odin:editgrid property="grid3" width="946" height="394" applyTo="gridDiv_grid2"  afteredit="deduct2"     bbarId="pagetoolbar"   pageSize="20" isFirstLoadData="true" forceNoScroll="false" url="/common/pageQueryAction.do?method=query" autoFill="false" >
		  <odin:gridJsonDataModel>
		  <odin:gridDataCol name="ake010" />
		  <odin:gridDataCol name="aaz212" />
		  <odin:gridDataCol name="aac001" />
	 	  <odin:gridDataCol name="aaz107" />
	 	  <odin:gridDataCol name="aaz217" />
	 	  <odin:gridDataCol name="aaz216" />
	 	  <odin:gridDataCol name="aaz213" />
	 	  <odin:gridDataCol name="aaz210" />
		  <odin:gridDataCol name="eke057" />
		  <odin:gridDataCol name="aae283" />
		  <odin:gridDataCol name="ake001" />
		  <odin:gridDataCol name="ake002" />
		   <odin:gridDataCol name="ake005" />
		  <odin:gridDataCol name="ake006" />     
		  <odin:gridDataCol name="aka067" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069"  />
		   <odin:gridDataCol name="ake007"  />
		  <odin:gridDataCol name="akc228" type="float" />
		  <odin:gridDataCol name="kbje" type="float" />
		  <odin:gridDataCol name="akc265" type="float" />
		  <odin:gridDataCol name="akc269" />
		    <odin:gridDataCol name="ekz025" />
		  <odin:gridDataCol name="aka075"  isLast="true"/> 
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
		 	 <odin:gridColumn  header="ake010" dataIndex="ake010" hidden="true"/>
		  <odin:gridColumn  header="aaz212" dataIndex="aaz212" hidden="true"/>
		  <odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true"/>
		  <odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true"/>
		  <odin:gridColumn  header="aaz217" dataIndex="aaz217" hidden="true"/>
		  <odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true"/>
		  <odin:gridColumn  header="aaz213" dataIndex="aaz213" hidden="true"/>
		  <odin:gridColumn  header="aaz210" dataIndex="aaz210" hidden="true"/>
		  	   <odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true"/>
		  <odin:gridColumn  header="医嘱明细序号"  dataIndex="eke057" width="30" hidden="true"/>
		  <odin:gridColumn  header="中心项目编码" dataIndex="ake001" width="90"/>
		  <odin:gridColumn  header="中心项目名称" dataIndex="ake002" width="110"/>
		  <odin:gridColumn  header="医院目录编码" dataIndex="ake005" width="90"/>
		  <odin:gridColumn  header="医院目录名称" dataIndex="ake006" width="100"/>
		  <odin:gridColumn  header="单位" dataIndex="aka067" width="60"/>
		  <odin:gridColumn  header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn  header="数量"  dataIndex="akc226" width="60"/>
		  <odin:gridColumn  header="金额"  dataIndex="aae019" width="60"/>
		  <odin:gridColumn  header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn  header="自付金额"  dataIndex="akc228" width="60"/>
		  <odin:gridColumn  header="可报金额"  dataIndex="kbje" width="60"/>
		    <odin:gridColumn  header="费用发生日期"  dataIndex="ake007" width="80"/>
	
		  <odin:gridEditColumn  header="扣除金额"  dataIndex="akc265" editor="number" edited="true"     width="60" />
		  <odin:gridEditColumn  header="扣除原因"  dataIndex="akc269" codeType="akc269" editor="select"  onSelect="doselect"  width="80" />
		   <odin:gridColumn  header="月结算状态"   dataIndex="ekz025" codeType="EKZ025"  editor="select" edited="false" width="80"  />
		
		  <odin:gridColumn  header="扣除类别"  dataIndex="aka075" hidden="true"     isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		{
	        data:[]
	    }
	    </odin:gridJsonData>
</odin:editgrid>
<script>
	Ext.onReady(function(){	
	
var query={}
query.aaz216='<%=request.getParameter("aaz216")%>';
   document.all.aaz216.value=query.aaz216;
query.aae283='<%=request.getParameter("aae283")%>';
   document.all.aae283.value=query.aae283;
document.all.eae020.value='<%=request.getParameter("eae020")%>';
if(query.aae283!=null||query.aae283!=null){
     medListquery(query);
   
     }

     
	}
	
	);
	    
	
</script> 
</odin:base>
</body>
</html>

