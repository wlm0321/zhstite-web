	
	var SQL="select /*+rule*/ a.opseno,d.opseno oriopseno,a.functionid,b.title functiontitle,a.aae002,a.aac001,a.aab001,a.digest,a.prcol1,a.prcol2,a.prcol3,a.prcol4,a.prcol5,a.prcol6,a.prcol7,a.prcol8,c.operatorname aae011,to_char(a.aae036,'yyyy-mm-dd hh24:mi:ss') aae036,a.eae024,b.rbflag ";
	SQL=SQL+"from sbds_userlog a,sysfunction b,sysuser c,operationaudit d where a.functionid=b.functionid and a.aae011=c.username and a.opseno=d.auopseno(+)";
	//权限过滤
	//alert(description);
	if(description!=null&&description=="民政"){//判断是否为民政人员是的启动日志权限过滤
		SQL=SQL+" and c.userid in (Select a.userid From Sysuserarearef a," +
				" (select t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030') " +
				" and aae100 = '1' ) t start with  t.aaa102 In " +
				" (Select areaid From Sysuserarearef Where " +
				" userid ='"+userid+"') " +
				" connect by prior t.aaa102 = t.aaa105) b Where a.aaa100 = b.aaa100 And " +
				" a.areaid = b.aaa102) ";
	}
	function simpleQuery(){
		var where=" and a.eae024='0'";
		//var querydate=document.all.querydate.value;
		//if(querydate!=""){
		//	where=where+" and a.aae036>=to_date('"+querydate+"','yyyy-mm-dd') and a.aae036<to_date('"+querydate+"','yyyy-mm-dd')+1";
		//}
		where=where+" and a.aae002="+opperiod;
		queryLog(where);
	}
	
	function simpleQueryByDate(){
		var where=" and a.eae024='0'";
		var querydate=document.all.querydate.value;
		if(querydate!=""){
			where=where+" and a.aae036>=to_date('"+querydate+"','yyyy-mm-dd') and a.aae036<to_date('"+querydate+"','yyyy-mm-dd')+1";
		}
		queryLog(where);
	}
	
	/*
	function complexQuery(){
		alert(document.all.complex_win.name);
		var querydates=document.all.complex_win.document.all.querydates.value;
		var querydatee=document.all.querydatee.value;
		var digest=document.all.digest.value;
		var where="";
		if(querydates!=""){
			where=where+" and a.aae036>=to_date('"+querydates+"','yyyy-mm-dd')";
		}
		if(querydatee!=""){
			where=where+" and a.aae036<to_date('"+querydatee+"','yyyy-mm-dd')+1";
		}
		if(digest!=""){
			where=where+" and a.digest like '%"+digest+"%'";
		}
		if(!document.all.rbflag.checked){
			where=where+" and a.eae024='0'";
		}
		//alert(where);
		//win.hide();
		queryLog(where);
		
	}*/
	
	function queryLog(where){
		var querySQL=SQL+where;
		if(functionid)
			querySQL=querySQL+" and a.functionid='"+functionid+"'";
		querySQL=querySQL+" order by a.functionid,a.aae036 desc";
		//document.all.sssd.innerHTML=querySQL; 
		var str=document.location.href;
		//alert(str);
		//var s=str.indexOf("122.225.26.90:8080");
		odin.loadPageGridWithQueryParams("opLogList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doDbClick(grid,rowIndex,e){
		//alert(window.dialogArguments.top.SysParam.sysdate);
		var ds=grid.store.data;
		var opseno=ds.itemAt(rowIndex).get("opseno");
		var oriopseno=ds.itemAt(rowIndex).get("oriopseno");
		//var url="<%=request.getContextPath()%>/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		//window.showModalDialog(url,window,"help:no;status:no;dialogWidth:500;dialogHeight:200");
		//location.href=url;
		showOriOpLog(oriopseno?oriopseno:opseno);
	}
	
	function doRollback(opseno){
		if(!confirm("是否确认回退？")) return;
		var url=contextPath+"/sys/OpLogAction.do?method=rollback";
		//alert(url);   
		odin.Ajax.request(url,{opseno:opseno},doRollbackSuccess,null);  
	}
	
	function doRollbackSuccess(rm){
		alert("回退成功");
		var grid=Ext.getCmp('opLogList');
		var record=grid.getSelectionModel().getSelections()[0];
		grid.store.remove(record);
	}
	
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	
	function opsenoToDetailUrl(opseno,params,record){
		//var url="<%=request.getContextPath()%>/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		//return "<a href='"+url+"'>"+opseno+"</a>";
		return "<a href='javascript:showOriOpLog("+(record.data.oriopseno?record.data.oriopseno:opseno)+")'>"+opseno+"</a>";
	}
	
	function renderDigest(value, params, record, rowIndex, colIndex, ds){
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}
	
	function opsenoToRollbackUrl(opseno,params,record){
		var eae024=record.data.eae024;
		if(eae024=="0"){//未回退
			var rbflag=record.data.rbflag;
			if(rbflag=="1"){//允许回退
				return "<a href=\"javascript:doRollback('"+opseno+"');\">回退</a>";
			}else{
				return "";
			}
		}else{
			return "<img src=\""+contextPath+"/img/chexiao.jpg\">";
		}
	}
	
	function opsenoToReprint(opseno){
		return "<a href='javascript:reprint("+opseno+")'>重新打印</a>";
	}
	
	function reprint(opseno){
		odin.Ajax.request(contextPath+"/sys/PrintAction.do?method=getPrintlog",
	  			{opseno:opseno},reprintSuccess);
	}
	
	function reprintSuccess(response){
		for(var i=0;i<response.data.length;i++){
			if(confirm("是否打印【"+response.data[i].title+"】？")){
				var preview=true;
				if(response.data[i].preview=="0"){
					preview=false;
				}
				odin.billPrint(response.data[i].repid,response.data[i].queryname,response.data[i].param,preview);				
			}
		}
	}
	
	function expExcelData(){
		expExcel("opLogList");
	} 
	
	function expExcel(gridName){
	     getGridColumnHeader(gridName);
	     var charArray=["A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"];
		 var xls = new ActiveXObject ( "Excel.Application" );
		 xls.visible = true;
		 var newBook = xls.Workbooks.Add;
		 newBook.Worksheets.Add;
		 newBook.Worksheets(1).Activate;
		 for(var i=0;i<expArray.length;i++){
		     for(var j=0;j<expArray[0].length;j++){
		       if(expArray[i][j].length>13){
		          newBook.Worksheets(1).Columns(charArray[j]).columnwidth=expArray[i][j].length;  // 设置列宽度为18px
		       }else{
		          newBook.Worksheets(1).Columns(charArray[j]).columnwidth=13;  // 设置列宽度为13px
		       }  
		       newBook.Worksheets(1).Cells(i+1,j+1).value=expArray[i][j];  
		       newBook.Worksheets(1).Columns(charArray[j]).WrapText = true;
		       newBook.Worksheets(1).Columns(charArray[j]).NumberFormatLocal = "@";
		     }
	         
		 }
	}
	
	var expArray,expArrayYk;
	function getGridColumnHeader(gridName){
		var grid=Ext.getCmp(gridName);
		var column=grid.colModel;
		var counts=column.getColumnCount();
	    expArray = new Array();
	    var k=0;
		var gridStore=Ext.getCmp(gridName).store;
		for(var i=0;i<gridStore.data.length+1;i++){
			var colArray=new Array();
			for(var j=1;j<counts;j++){
				if(i==0&&column.isHidden(j)!=true){
	                colArray[k]=column.getColumnHeader(j);
					expArray[i]=colArray;
					k++;
				}					
				if(i>0&&column.isHidden(j)!=true){
					var flag=false;
	                var dataIndex=column.getDataIndex(j);
					try{
					  eval(dataIndex+'_select');
					}catch(e){
					    flag=true;
					}          
	                if(flag){
	                   if(gridStore.data.itemAt(i-1).get(dataIndex)==null||gridStore.data.itemAt(i-1).get(dataIndex)==""){
	                       colArray[k]=".";
					       expArray[i]=colArray;    	                   
	                   }else{
	                   	   colArray[k]=gridStore.data.itemAt(i-1).get(dataIndex);
					       expArray[i]=colArray; 
	                   }              	
	                }else{ 	
	                   var sel_data  = eval(dataIndex+"_select");
	                   var value=gridStore.data.itemAt(i-1).get(dataIndex);
	                   for(var m=0;m<sel_data.length;m++)
	                   {
		                   	if(sel_data[m][0] == value)
		                   	{
		                   		value = sel_data[m][1];
		                   		break;
		                   	}
	                   }                  
	                   colArray[k]=value;
					   expArray[i]=colArray;                	
	                }
					k++;
				}
				if(j==counts-1){
					k=0;
				}			
			} 		
		}
	
	}
	
	function getGridColumnHeaderForExpYk(gridName){
		var grid=Ext.getCmp(gridName);
		var column=grid.colModel;
		var counts=column.getColumnCount();
	    expArrayYk = new Array();
	    var k=0;
		var gridStore=Ext.getCmp(gridName).store;
		for(var i=0;i<gridStore.data.length+1;i++){
			var colArray=new Array();
			for(var j=1;j<counts;j++){
				if(i==0&&column.isHidden(j)!=true){
	                colArray[k]=column.getColumnHeader(j);
					expArray[i]=colArray;
					k++;
				}
				if(i>0&&column.isHidden(j)!=true){
					var flag=false;
	                var dataIndex=column.getDataIndex(j); 
	                if(dataIndex=="aae135"||dataIndex=="aac156"){
	                   colArray[k]=value;
					   expArray[i]=colArray;                	
					   k++;
	                }                     
				}									
				if(j==counts-1){
					k=0;
				}			
			} 		
		}
	}


