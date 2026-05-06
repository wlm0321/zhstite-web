
function checkAab301Succ(response)
{
	if(response.data!=""||reponse.data!=null)
	{
		odin.reSetSelectData('aab301',response.data);	
		odin.setSelectValue('aab301',response.data[0].key);
	}
}
function checkEab009Succ(response)
{
	if(response.data!=""||reponse.data!=null)
	{
		odin.reSetSelectData('eab009',response.data);	
		odin.setSelectValue('eab009',response.data[0].key);
	}
}
function checkEab030Succ(response)
{
	if(response.data!=""||reponse.data!=null)
	{
		odin.reSetSelectData('eab030',response.data);
		odin.setSelectValue('eab030',response.data[0].key);
	}
}
function search()
{
	var aab301=document.all.aab301.value;
	var eab009=document.all.eab009.value;	
	var eab030=document.all.eab030.value;
	var aac002=document.all.aac002.value;
	var hh=document.all.hh.value;
	
	
	var sql="select a.aab301,a.eab009,a.eab030,a.aac002,a.hh,a.aac003 from dc02 a,aa50 b,ae02 c where" +
			" a.aaz308=b.aaz308 and b.aaz002=c.aaz002 and c.aaa121='A40012' and  a.aae016='0' ";
	if(aab301!=null&&aab301!="")
	{
		sql+= " and a.aab301='"+aab301+"'" ;
	}
	if(eab009!=null&&eab009!="")
	{
		sql+=" and a.eab009=(select aaa103 from aa10 where aaa100='EAB009' and aaa102='"+eab009+"')";
	}
	if(eab030!=null&&eab030!="")
	{
		sql+=" and a.eab030=(select aaa103 from aa10 where aaa100='EAB030' and aaa102='"+eab030+"')";
	}
	if(aac002!=null&&aac002!="")
	{
		sql+=" and a.aac002='"+aac002+"'";
	}
	if(hh!=null&&hh!="")
	{
		sql+=" and a.hh='"+hh+"'";
	}
	sql+=" order by a.bh1,a.bh2";
	var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    //odin.alert(sql)
    odin.loadPageGridWithQueryParams('grid', params);
    
}

function doDbClick(grid,rowIndex,e)
{
	var gridData=Ext.getCmp("grid").store;
	var aac002 = gridData.data.itemAt(rowIndex).get('aac002');
	window.showModalDialog("check.jsp?aac002="+aac002,MDParam,"help:no;status:no;dialogWidth:49;dialogHeight:33"); 
	search();
}
function query()
{
	
}
function save()
{
	
}
function clear()
{
	
}
function compute()
{
}

