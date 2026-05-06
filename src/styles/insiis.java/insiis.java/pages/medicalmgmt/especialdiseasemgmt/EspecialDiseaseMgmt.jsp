<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>规定病对应目录库维护</title>
<odin:head/>
</head>
<odin:MDParam></odin:MDParam>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:SysParam/>
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<script type="text/javascript" src="EspecialDiseaseMgmt.js"></script>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query1" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialdiseasemgmt/SaveAction.do?method=save" method="post">
<table width="98%">
<tr>
  <td>
     <odin:groupBox title="请选择规定病">
			<table border="0" id="myform1" align="center" width="98%" cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   	<tr>  	
			   		<odin:select property="aka035" label="规定病名称"  codeType="AKA035_SP" width="145"/> 
			   		<td></td>
			   		<td></td>
			   		<td></td>
			   		<td></td>
               </tr>			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
    
	<div id="d1">
	  <odin:groupBox title="目录查询条件">
	  <table border="0" id="myform1" align="center" width="98%" cellpadding="0" cellspacing="0">
	    <odin:tabLayOut /> 
	    <tr>  	
	  	  <odin:select property="ake0031" label="目录类别" codeType="AKE003" onchange="tt" size="17"></odin:select>
	  	  <odin:textEdit property="ake001_1" label="中心编号" size="20"></odin:textEdit>
	  	  <odin:textEdit property="ake002_1" label="中心名称" size="20"></odin:textEdit>
        </tr>		
		<tr>
	  	  <odin:textEdit property="aka020_1" label="拼音简码" size="20"></odin:textEdit>
	  	  <odin:textEdit property="aka021_1" label="五笔简码" size="20"></odin:textEdit>	 
	  	  <odin:dateEdit property="aae030_1" label="有效时间点" onkeydown="doTab(this)" onblur="doTime(this)" size="18" colspan="1"  /> 
		</tr>
		<tr>
		    <odin:dateEdit property="aae030_bg" label="开始时间" size="18" onkeydown="doTab(this)" onblur="doTime(this)" />
	        <odin:dateEdit property="aae030_ed" label="结束时间" size="18" onkeydown="doTab(this)" onblur="doTime(this)" />
	    	<td align="right" ><odin:button text="查询(<U>Q</U>)" handler ="getInfo1" /></td>
	    </tr>
		</table>
	  </odin:groupBox>
	  <odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	  <odin:toolBar property="myToolBar1">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="删除" handler="update" tooltip="删除行数据"></odin:buttonForToolBar>
			<odin:buttonForToolBar text="导出" handler="expPersonInfo"   isLast="true"  ></odin:buttonForToolBar> 		
		</odin:toolBar>
		<odin:editgrid property="grid1" topBarId="myToolBar1" title="规定病用药范围目录" width="760" height="360" bbarId="pagetoolbar"
			isFirstLoadData="false" autoFill="false" pageSize="200" forceNoScroll="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel> 
			<odin:gridDataCol name="check"/>
			<odin:gridDataCol name="aaz254" />
			<odin:gridDataCol name="aka035" />
			<odin:gridDataCol name="eke070" /> 
			<odin:gridDataCol name="eke013" /> 
			<odin:gridDataCol name="ake001" /> 
			<odin:gridDataCol name="ake002" /> 
			<odin:gridDataCol name="aka070" />
			<odin:gridDataCol name="aka043" /> 
			<odin:gridDataCol name="aka061" /> 
			<odin:gridDataCol name="aka074" /> 
			<odin:gridDataCol name="aka041" /> 
			<odin:gridDataCol name="eke001" /> 
			<odin:gridDataCol name="aka042" /> 
     		<odin:gridDataCol name="eke047" />
      		<odin:gridDataCol name="eke004" />
			<odin:gridDataCol name="aae030" /> 
			<odin:gridDataCol name="aae031" /> 
			<odin:gridDataCol name="aka057" /> 
			<odin:gridDataCol name="aae036" /> 
			<odin:gridDataCol name="aae013" /> 
			<odin:gridDataCol name="aka044" /> 
		    <odin:gridDataCol name="aae100" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridColumn dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true" width="30"/>
			<odin:gridColumn hidden="true" header="范围ID" width="100" dataIndex="aaz254"/>
			<odin:gridColumn hidden="true" header="病种编码" width="100" dataIndex="aka035"/>
		    <odin:gridColumn header="省统一编码"  dataIndex="ake001" width="120"/>
		    <odin:gridColumn header="13位编码" dataIndex="eke013" width="100"/>
		    <odin:gridColumn hidden="false" header="病种名称" width="100" dataIndex="eke070"/>
		    <odin:gridColumn header="中心名称"  dataIndex="ake002" width="120"/>
		    <odin:gridColumn header="剂型" dataIndex="aka070" width="60"/>
		    <odin:gridColumn header="招标通用名" dataIndex="aka043" width="60"/>
		    <odin:gridColumn header="招标商品名" dataIndex="aka061" width="60"/>
		    <odin:gridColumn header="规格" dataIndex="aka074" width="60"/>
		    <odin:gridColumn header="转换比" dataIndex="aka041" width="60"/>
		    <odin:gridColumn header="生产产家" dataIndex="eke001" width="60"/>
		    <odin:gridColumn header="包装材质" dataIndex="aka042" width="60"/>
  			<odin:gridColumn header="限制标记" dataIndex="eke047" width="80"/>
 			<odin:gridColumn header="批次" dataIndex="eke004" width="80"/>
		    <odin:gridColumn header="生效日期"  dataIndex="aae030" width="80"/>
		    <odin:gridColumn header="失效日期"  dataIndex="aae031" width="80"/>
		    <odin:gridColumn header="自付比例"  dataIndex="aka057" width="80"/>
		    <odin:gridColumn header="变更日期"  dataIndex="aae036" width="80"/>
		    <odin:gridColumn header="状态"  dataIndex="aae100" codeType="AAE100" editor="select" edited="false" width="60" />
		    <odin:gridColumn header="招标编码"  dataIndex="aka044" width="80"/>
		    <odin:gridColumn header="限制内容" dataIndex="aae013" width="280" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		    {
		    	data:[]
		    }				
		</odin:gridJsonData>		
		</odin:editgrid>
	</div>
	<odin:groupBoxNew contentEl="d1" property="mygroupBox1" collapsible="true"></odin:groupBoxNew>
	<div id="d2">
	  <odin:groupBox title="目录查询条件" width="50">	
		<table border="0" cellpadding="0" cellspacing="0" align="center" width="98%" >
	    <odin:tabLayOut /> 
			<tr>
				<odin:select property="ake003" label="目录类别" codeType="AKE003" size="17"></odin:select>
				<odin:textEdit property="ake001" label="中心编号" size="20"></odin:textEdit>		
				<odin:textEdit property="ake002" label="中心名称" size="20"></odin:textEdit>																
			</tr>
			<tr>
				<odin:textEdit property="aka020" label="拼音简码" size="20"></odin:textEdit>		
				<odin:textEdit property="aka021" label="五笔简码" size="20"></odin:textEdit>
				<odin:dateEdit property="aae030" label="有效时间点"   onkeydown="doTab(this)" onblur="doTime(this)" size="16"  colspan="1"  />	
			 	<odin:hidden property="flag"/>
				<odin:hidden property="biaoji"/>
			</tr>
			<tr>
		        <td  colspan="3"></td>
		        <td  align="center" ><odin:button text="查询(<U>Q</U>)" handler ="query1" /></td>
		    </tr>
		</table>
	</odin:groupBox>
		<odin:gridSelectColJs name="ake003" codeType="AKE003"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aka065" codeType="AKA065"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aka035" codeType="AKA035_SP"></odin:gridSelectColJs>
		<odin:toolBar property="myToolBar">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加" isLast="true" handler="save" tooltip="增加数据"></odin:buttonForToolBar>
		</odin:toolBar>
		<odin:editgrid property="grid2" topBarId="myToolBar" autoFill="false" title="药品诊疗列表" width="760" height="360" bbarId="pagetoolbar"
			isFirstLoadData="false" autoFill="false" pageSize="200" forceNoScroll="false" url="/common/pageQueryAction.do?method=query">
		<odin:gridJsonDataModel >
		  	<odin:gridDataCol name="check"/>
		  	<odin:gridDataCol name="aaz231" />							  
		  	<odin:gridDataCol name="ake003" />
		  	<odin:gridDataCol name="eke013" />
		  	<odin:gridDataCol name="ake001" />
		  	<odin:gridDataCol name="aka035" />
		  	<odin:gridDataCol name="ake002" />
		  	<odin:gridDataCol name="aka070" />
		  	<odin:gridDataCol name="aka043" /> 
			<odin:gridDataCol name="aka061" /> 
			<odin:gridDataCol name="aka074" /> 
			<odin:gridDataCol name="aka041" /> 
			<odin:gridDataCol name="eke001" /> 
			<odin:gridDataCol name="aka042" /> 
 		  	<odin:gridDataCol name="eke047" />
  		  	<odin:gridDataCol name="eke004" />
		  	<odin:gridDataCol name="aka052" />
		  	<odin:gridDataCol name="aka065" /> 
		  	<odin:gridDataCol name="aae030" />
		  	<odin:gridDataCol name="aae031" /> 
		  	<odin:gridDataCol name="aka057" /> 
		  	<odin:gridDataCol name="aae013" /> 
		  	<odin:gridDataCol name="aae100" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn></odin:gridRowNumColumn>
		  	<odin:gridColumn  dataIndex="check" gridName="grid2" header="selectall" editor="checkbox" edited="true" width="30"/>
		  	<odin:gridColumn  hidden="true" header="目录ID" dataIndex="aaz231" width="100"/>
		  	<odin:gridColumn  hidden="true" header="目录类别" dataIndex="ake003" codeType="AKE003" editor="select" edited="false" width="80"/>
		  	<odin:gridColumn  header="省统一编码" dataIndex="ake001" width="100"/>
		  	<odin:gridColumn  header="13位编码" dataIndex="eke013" width="100"/>
		  	<odin:gridColumn  hidden="false" header="规定病名称" dataIndex="aka035" codeType="AKA035_SP" editor="select" edited="false" width="100"/>
		  	<odin:gridColumn  header="中心名称" dataIndex="ake002" width="120"/>
		  	<odin:gridColumn  header="剂型" dataIndex="aka070" width="60"/>
		    <odin:gridColumn header="招标通用名" dataIndex="aka043" width="60"/>
		    <odin:gridColumn header="招标商品名" dataIndex="aka061" width="60"/>
		    <odin:gridColumn header="规格" dataIndex="aka074" width="60"/>
		    <odin:gridColumn header="转换比" dataIndex="aka041" width="60"/>
		    <odin:gridColumn header="生产产家" dataIndex="eke001" width="60"/>
		    <odin:gridColumn header="包装材质" dataIndex="aka042" width="60"/>
		  	<odin:gridColumn  header="限制标记" dataIndex="eke047" width="80"/>
		  	<odin:gridColumn  header="批次" dataIndex="eke004" width="80"/>
		  	<odin:gridColumn  hidden="true" header="单位" dataIndex="aka052" width="80"/>
		  	<odin:gridColumn  header="收费类别" dataIndex="aka065" codeType="AKA065" editor="select" edited="false" width="80"/>
		  	<odin:gridColumn  header="生效时间" dataIndex="aae030" width="80"/>
		  	<odin:gridColumn  header="失效时间" dataIndex="aae031" width="80"/>
		  	<odin:gridColumn  header="自付比例"  dataIndex="aka057" width="80"/>
		  	<odin:gridColumn  header="备注"  hidden="true" dataIndex="aae013" editor="text" width="80"/>
		  	<odin:gridColumn  header="状态"  dataIndex="aae100" codeType="AAE100" editor="select" edited="false" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
		    {
		    	data:[]
		    }				
		</odin:gridJsonData>		
		</odin:editgrid>   
    </div>
	<odin:groupBoxNew contentEl="d2" property="mygroupBox2" collapsible="true"></odin:groupBoxNew>        
</odin:form>
</odin:base>
<script type="text/javascript">
Ext.onReady(function(){
	if(MDParam.param1=='2'){//2:规定病对应目录库增加维护
		Ext.getCmp('mygroupBox2').show();
		Ext.getCmp('mygroupBox1').hide();
	}
	else{//1:规定病对应目录库维护查询 3:规定病对应目录库维护
		Ext.getCmp('mygroupBox2').hide();
		Ext.getCmp('mygroupBox1').show();
	}
	//document.getElementById("ake003_1").style.display="none";
})
</script>
</body>
</html>

