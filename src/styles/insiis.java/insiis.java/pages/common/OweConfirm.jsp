<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>欠费确认</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aae140" codeType="AAE140" />
<odin:grid property="oweList" title="缴费明细" width="550" height="300" autoFill="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aae140"/>
	<odin:gridDataCol name="aae003" />
	<odin:gridDataCol name="aae180" type="float"/>
	<odin:gridDataCol name="eac003" />
	<odin:gridDataCol name="aae058" type="float"/>
	<odin:gridDataCol name="aae020" type="float"/>
  	<odin:gridDataCol name="aae022" type="float" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn header="险种"  width="100" dataIndex="aae140" codeType="AAE140" editor="select"/>
  	<odin:gridColumn header="应收年月"  width="60" dataIndex="aae003"/>
  	<odin:gridColumn header="缴费基数"  width="70" dataIndex="aae180"/>
  	<odin:gridColumn header="月数"  width="60" dataIndex="eac003"/>
  	<odin:gridColumn header="应收总额"  width="70" dataIndex="aae058"/>
  	<odin:gridColumn header="单位应缴"  width="70" dataIndex="aae020"/>
  	<odin:gridEditColumn header="个人应缴" width="70" dataIndex="aae022" editor="number" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<span style='font-size:12px'>是否继续？</span>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="&nbsp;&nbsp;是&nbsp;&nbsp;" handler="yes"/></td>
    			<td width="60"><odin:button text="&nbsp;&nbsp;否&nbsp;&nbsp;" handler="no"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
<script>
	window.returnValue=false;
	function yes(){
		window.returnValue=true;
		window.close();
	}
	function no(){
		window.returnValue=false;
		window.close();
	}
	
	Ext.onReady(function(){
		var oweData = window.dialogArguments;
		var oweStore=Ext.getCmp("oweList").store;
  		var rs=new Array(oweData.length);
  		for(i=0;i<oweData.length;i++){
            rs[i] = new Ext.data.Record(oweData[i]);
        }
		oweStore.removeAll();
  		oweStore.add(rs);		
	});
</script>
</odin:base>
</body>
</html>

