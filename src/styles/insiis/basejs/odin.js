/***
 * **************************
 * 浙大网新恩普软件有限公司
 * 核三框架标签库的核心js文件
 * version:1.0.4
 * 【『因义乌和网上申报都做了本地化，所以此文件不能直接覆盖。』】
 * **************************
 */
var odin = {
	version:'1.0.0', /**系统版本号**/
    defaultTitle:'系统提示',
    msg : '正在处理中...',
    msgCls : 'x-mask-loading',
	ajaxaSynchronous:true,/*****ajax默认的同步异步标志，false为同步，true为异步*******/
    confirm:function(info,fun,title){
    	var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	     Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:200,
           buttons: Ext.MessageBox.OKCANCEL,
           multiline: false,
           fn: fun
       });
    },
    alert:function(info,fun,title){
        var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	    Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:200,
           buttons: Ext.MessageBox.OK,
           multiline: false,
           fn: fun
       });
    },
    prompt:function(info,fun,title){
        var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
        Ext.MessageBox.prompt(boxtitle,info,fun);
    },
    promptWithMul:function(info,fun,title){
    	var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	    Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:300,
           buttons: Ext.MessageBox.OKCANCEL,
           multiline: true,
           fn: fun
       });
    },
    error:function(info,fun,title){
        var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	    Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:200,
           buttons: Ext.MessageBox.OK,
           multiline: false,
           fn: fun,
           icon:Ext.MessageBox.ERROR
       });
    },
	question:function(info,fun,title){
        var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	    Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:200,
           buttons: Ext.MessageBox.OKCANCEL,
           multiline: false,
           fn: fun,
           icon:Ext.MessageBox.QUESTION
       });
    },
	warning:function(info,fun,title){
        var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	    Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:200,
           buttons: Ext.MessageBox.OK,
           multiline: false,
           fn: fun,
           icon:Ext.MessageBox.WARNING
       });
    },
    info:function(info,fun,title){
        var boxtitle = odin.defaultTitle;
    	if(title){
    	   boxtitle = title;
    	}
	    Ext.MessageBox.show({
           title: boxtitle,
           msg: info,
           width:200,
           buttons: Ext.MessageBox.OK,
           multiline: false,
           fn: fun,
           icon:Ext.MessageBox.INFO
       });
    },
    
    onFilterCode:function(){ 
		var obj = event.srcElement; 
		if(obj.value=="")
		{
		    Ext.get(obj).prev().value = '';
		}else{
		    var reg = /^\d+/;
		    if(obj.value.match(reg))
		    {
		        if(obj.value.replace(/\d+/,'').length>4)
		        {
		            Ext.get(obj).prev().value = obj.value.match(reg);
		            obj.value = obj.value.replace(/\d+/,'').substring(4);
		        }else{
		           obj.value = '';
		           Ext.get(obj).prev().value = '';
		        }
		    }else{
		        if(Ext.get(obj).prev().value == '')
		        {
		            obj.value = '';
		        }else{
		            //
		        }
		    }
		}
    },
    changeCodeText:function(field){
        Ext.get(field.getId()).next().value = Ext.get(field.getId()).next().value.replace(/\d+/,'').substring(4);
        if(Ext.get(field.getId()).next().value=="")
        {
            field.setValue('');
        }
    },
    setSelectValue:function(id,newvalue){
        var value = document.all(id).value;
		if(newvalue==null) newvalue = "";
		if(typeof newvalue == 'undefined') newvalue = "";
        value = newvalue;
        document.all(id).value = value;
		//alert("value:"+value);
        if(value!=null&&value!=""){ 
	        var store = Ext.getCmp(id+"_combo").store;
	        var length = store.getCount();
	        //alert("length:"+length);
	        var isExsist = false;
	        for(i=0;i<length;i++)
	        {
	            var rs = store.getAt(i);
	            if(rs.get('key')==value)
	            {
	                var newValue = rs.get('value');
	                if(newValue.indexOf('&nbsp;')>0){
		                newValue = newValue.replace(/\d+/,'').replace(/&nbsp;/g,'');
	                }
	                Ext.getCmp(id+"_combo").setValue(newValue);
	                isExsist = true
	                break;
	            }
	        }
	        if(!isExsist){
	            Ext.getCmp(id+"_combo").setValue(value);
	        }
        }else{
			Ext.getCmp(id+"_combo").setValue('');
		}
    },
    doAccForSelect:function(field){
        var comboId = field.getId();
        var id = comboId.substring(0,comboId.indexOf("_"));
        //alert(id);
        var store = Ext.getCmp(comboId).store;
        var length = store.getCount();
        var isExsist = false;
		//alert("odin:"+field.getValue());
        for(i=0;i<length;i++)
        {
            var rs = store.getAt(i);
            if(rs.get('value')==field.getValue())
            {
                isExsist = true;
                Ext.get(id).value = rs.get('key');
                var newValue = field.getValue();
                if(newValue.indexOf('&nbsp;')>0){
	                newValue = newValue.replace(/\d+/,'').replace(/&nbsp;/g,'');
	                Ext.getCmp(comboId).setValue(newValue);
                }
                break;
            }
            if(rs.get('key')==field.getValue()){
                isExsist = true;
                break;
            }
        }
		//alert("isExsist:"+isExsist);
        if(!isExsist){
            Ext.get(id).value = field.getValue();
        }
        document.all(id).value = Ext.get(id).value;
        //alert(Ext.get(id).value);
    },
    setHiddenTextValue:function(combo,record,index ){
        var comboId = combo.getId();
        var value = record.get('key');
        var id = comboId.substring(0,comboId.indexOf("_"));
        Ext.get(id).value = value;
        var newValue = record.get('value');
        if(newValue.indexOf('&nbsp;')>0){
	        newValue = newValue.replace(/\d+/,'').replace(/&nbsp;/g,'');
        } 
        combo.setValue(newValue);
        document.all(id).value = Ext.get(id).value;
        //alert(id+"||"+Ext.get(id).value);
    },
    fillLeft:function(oldstr,ch,len){
    	var newstr=oldstr;
    	for(var i=oldstr.length;i<len;i++){
    		newstr=ch+newstr;
    	}
    	return newstr;
    },
    fillRight:function(oldstr,ch,len){
    	var newstr=oldstr;
    	for(var i=oldstr.length;i<len;i++){
    		newstr=newstr+ch;
    	}
    	return newstr;
    },
    Ajax:{
		/**
		 * ajax
		 * @param {Object} reqUrl
		 * @param {Object} reqParams
		 * @param {Object} successFun
		 * @param {Object} failureFun
		 * @param {Object} asynchronous 同步异步标志，true为异步，false为同步
		 * @param {Object} isMask 是否要做mask遮罩处理
		 */
    	request:function(reqUrl,reqParams,successFun,failureFun,asynchronous,isMask){
    		Ext.Ajax.timeout=30000000;
    		var el = Ext.get(document.body);
			if (isMask!=null&&isMask==false) { 
				//参数存在且为false
				//alert('参数存在且为false');
			}else{
				el.mask(odin.msg, odin.msgCls);
			}
			if (asynchronous == null) {
				asynchronous = odin.ajaxaSynchronous;
			}
			if (asynchronous!=false) {
				asynchronous = true;
			}
			return	Ext.Ajax.request({
					url: reqUrl,
					success: doSuccess,
					failure: doFailure,
					params: reqParams,
					asynchronous: asynchronous
				});
			function doSuccess(request){
				el.unmask();
				var response=null;
				try{
					response=eval('('+request.responseText+')');
				}catch(err){
					alert("Ajax请求返回的数据非法！");
					throw err;
				}
				if(response.messageCode=="0"){//请求成功
					if(successFun){//有成功回调函数
						successFun(response);
					}else{
						alert(response.mainMessage);
					}
				}else{//请求失败
					if(failureFun){//有失败回调函数
						failureFun(response);
					}else{
						var errmsg=response.mainMessage;
						if(response.detailMessage!=""){
							errmsg=errmsg+"\n详细信息:"+response.detailMessage;
						}
						alert(errmsg);
					}
				}
			}
			
			function doFailure(request){
				el.unmask();
				alert("Ajax请求失败，请与系统管理员联系！("+request.status+")");
			}	
	    },
	    formatDate:function(jsonDate){
	    	if(!jsonDate) return null;
	    	
	    	var year=String(jsonDate.year+1900);
	    	var month=String(jsonDate.month+1);
	    	var date=String(jsonDate.date);
	    	month=odin.fillLeft(month,"0",2);
	    	date=odin.fillLeft(date,"0",2);
	    	var theDate=year+"-"+month+"-"+date;
	    	return theDate;
	    },
	    formatDateTime:function(jsonDate){
	    	if(!jsonDate) return null;
	    	
	    	var year=String(jsonDate.year+1900);
	    	var month=String(jsonDate.month+1);
	    	var date=String(jsonDate.date);
	    	var hour=String(jsonDate.hours);
	    	var minute=String(jsonDate.minutes);
	    	var second=String(jsonDate.seconds);
	    	month=odin.fillLeft(month,"0",2);
	    	date=odin.fillLeft(date,"0",2);
	    	hour=odin.fillLeft(hour,"0",2);
	    	minute=odin.fillLeft(minute,"0",2);
	    	second=odin.fillLeft(second,"0",2);
	    	var theDateTime=year+"-"+month+"-"+date+" "+hour+":"+minute+":"+second;
	    	return theDateTime;
	    }
    },
    enterToTab:function(){
    	//alert("ok");
    	var e=window.event.srcElement;
    	var type=e.type;
    	if(type!='button'&&type!='textarea'&&event.keyCode==13){
    		event.keyCode=9;
    	}
    },
    doOpLog:function(theForm){  
    	//操作日志处理
    	var prsource;
    	try{
    		prsource=eval(MDParam.prsource);
    	}catch(e){
			return null;
		}
		if(prsource){
	    	/*var digest=new Array(10);
	    	for(var i=0;i<10;i++){
	    		digest[i]="";
	    	}
	    	//获取操作日志摘要信息
	    	var len=Math.min(prsource.length,10);
	    	for(var i=0;i<len;i++){
	    		var prop=prsource[i].property;
	    		if(prop=="") continue;
	    		
	    		var el=document.getElementById(prop);
	    		if(el){
	    			digest[i]=el.value;
	    		}
	    	}
	    	*/
	    	var len=prsource.length;
	    	var items=new Array(len);
	    	for(var i=0;i<len;i++){
	    		items[i]="";
	    	}
	    	for(var i=0;i<len;i++){
	    		var prop=prsource[i].property;
	    		if(prop=="") continue;
	    		
	    		var type=prsource[i].type;
	    		if(type&&type=="select"){
	    			prop=prop+"_combo";
	    		}
	    		var el=document.getElementById(prop);
	    		if(el){
	    			if(type&&type.toLowerCase()=="text"){
	    				items[i]=el.innerHTML;
	    			}else{
	    				items[i]=el.value;
	    			}
	    		}
	    	}
	    	var digest="";
	    	for(var i=2;i<len;i++){
	    		if(items[i]=="") continue;
	    		
	    		digest=digest+","+prsource[i].label+":"+items[i];
	    	}
	    	if(digest!=""){
	    		digest=digest.substring(1);
	    	}
	    	//获取原始界面信息
	    	//var oriSource="<html>"+document.documentElement.innerHTML+"</html>";
	    	var oriSource=document.documentElement.outerHTML;
	    	//alert(oriSource);
	    	//去掉javascript内容
	    	var oriSource=oriSource.replace(/<script([^>]*?>([^<]*(<[^\/]*)*))<\/script>/gi,"");
	    	/*var userlog={functionid:MDParam.functionid,
	    				 aac001:digest[0],
	    				 aab001:digest[1],
	    				 prcol1:digest[2],
	    				 prcol2:digest[3],
	    				 prcol3:digest[4],
	    				 prcol4:digest[5],
	    				 prcol5:digest[6],
	    				 prcol6:digest[7],
	    				 prcol7:digest[8],
	    				 prcol8:digest[9],
	    				 orisource:oriSource
	    				};*/
	    	var userlog={functionid:MDParam.functionid,
	    				 aac001:items[0],
	    				 aab001:items[1],
	    				 digest:digest,
	    				 prcol1:"",
	    				 prcol2:"",
	    				 prcol3:"",
	    				 prcol4:"",
	    				 prcol5:"",
	    				 prcol6:"",
	    				 prcol7:"",
	    				 prcol8:"",
	    				 orisource:oriSource
	    				};
	    	//var srtUserlog=JSON.stringify(userlog);
	    	var srtUserlog=Ext.util.JSON.encode(userlog);
	    	//alert(srtUserlog);
	    	return srtUserlog;
	    }else{
	    	return null;
	    }
    },
    /*submit:function(theForm){//表单方式提交保存
    	//操作日志处理
    	var srtUserlog=this.doOpLog(theForm);
    	//alert(srtUserlog);
	    if(srtUserlog){
	    	//向表单中插入操作日志隐藏字段    	
	    	var userlogNode=document.getElementById("userlog");
	    	if(!userlogNode){
	    		userlogNode=document.createElement("input");
	    		userlogNode.setAttribute("name","userlog");
	    		userlogNode.setAttribute("type","hidden");	    		
	    		theForm.appendChild(userlogNode);
	    	}
	    	userlogNode.setAttribute("value",String(srtUserlog));	
	    }	
	    
	    theForm.submit();		 
    },*/
    submit:function(theForm,successFun,failureFun){//Ajax方式提交保存
    	var params={};	
    	//将表单域中的数据转换成参数对象
    	var elList=theForm.getElementsByTagName("input");
		//var areaList = theForm.getElementsByTagName("textarea");
		//if (areaList.length > 0) {
		//	elList = elList.concat(areaList);
		//}
    	for(var i=0;i<elList.length;i++){ 
    		if(elList.item(i).name&&elList.item(i).name.indexOf("-")==-1){
	    		var exp="params."+elList.item(i).name+"="+Ext.util.JSON.encode(elList.item(i).value);
	    		//alert(exp);
	    		eval(exp);
    		}
    	}   
    	
    	elList=theForm.getElementsByTagName("textarea");
    	for(var i=0;i<elList.length;i++){ 
    		if(elList.item(i).name&&elList.item(i).name.indexOf("-")==-1){
	    		var exp="params."+elList.item(i).name+"="+Ext.util.JSON.encode(elList.item(i).value);
	    		//alert(exp);
	    		eval(exp);
    		}
    	} 
    	//操作日志处理
    	var srtUserlog=this.doOpLog(theForm);
    	if(srtUserlog){
    		params.userlog=String(srtUserlog);
    	}
    	if (odin.checkValue(theForm) == true) { //做通一校验判断
			this.Ajax.request(theForm.action, params, successFun, failureFun);
		}
    },
    formClear:function(theForm){
    	var elList=theForm.getElementsByTagName("input");
    	for(var i=0;i<elList.length;i++){
    		elList.item(i).setAttribute("value","");
    	}
    },
    reset:function(){
    	//location.reload();
    	location.href=contextPath+MDParam.location;
    },
    loadPageGridWithQueryParams:function(gridId,params){
        var store = Ext.getCmp(gridId).getStore(); 
        if(Ext.getCmp(gridId).getTopToolbar() && Ext.getCmp(gridId).getTopToolbar().pageSize){
        	params.limit = Ext.getCmp(gridId).getTopToolbar().pageSize;
        }else if(Ext.getCmp(gridId).getBottomToolbar() && Ext.getCmp(gridId).getBottomToolbar().pageSize){
            params.limit = Ext.getCmp(gridId).getBottomToolbar().pageSize;
        }else{
            params.limit = sysDefaultPageSize;
        }  
        store.on('beforeload', function(ds) { 
		    ds.baseParams = params;
        });     
        store.load();
    },
    loadGridData:function(gridId,params,beforeloadFun){
        var store = Ext.getCmp(gridId).getStore(); 
        store.on('beforeload', function(ds) { 
            if(beforeloadFun){beforeloadFun(ds)};
		    ds.baseParams = params;
        });     
        store.load();
    },
    showWindowWithSrc:function(windowId,newSrc){
        if (document.all("iframe_" + windowId) != null) {
			document.all("iframe_" + windowId).src = newSrc;
			window.setTimeout('Ext.getCmp(\"'+windowId+'\").show(Ext.getCmp(\"'+windowId+'\"))',200);
		}
		else {
			Ext.getCmp(windowId).show(Ext.getCmp(windowId));
		} 
    },
    showWindowWithSrc1:function(windowId,newSrc){
		if (document.getElementById("iframe_" + windowId) != null) {
			document.getElementById("iframe_" + windowId).src = newSrc;
			window.setTimeout('Ext.getCmp(\"'+windowId+'\").show(Ext.getCmp(\"'+windowId+'\"))',200);
		}
		else {
			Ext.getCmp(windowId).html = "<iframe style=\"background:white;border:none;\" width=\"100%\" height=\"100%\" id=\"iframe_" + windowId + "\" name=\"iframe_" + windowId + "\" src=\"" + newSrc + "\"></iframe>";
			window.setTimeout('Ext.getCmp(\"'+windowId+'\").show(Ext.getCmp(\"'+windowId+'\"))',200);
		}
    },
    changeToUrl:function(value, params, record,rowIndex,colIndex,ds){
        return "<a href='www.baidu.com?test="+record.data.price+"&test2="+record.data.change+"'>"+value+"</a>";
    },
    gridCellClick:function(grid,rowIndex,colIndex,event){
        //alert(colIndex);
        if(colIndex%2==0){
            grid.getColumnModel().setEditable(colIndex,false);
        }else if(colIndex!=3){
            grid.getColumnModel().setEditable(colIndex,true);
        }
    },
    afterEditForEditGrid:function(e){
        var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var sel_data;
		if (odin.cueSelectArrayData.length > 0) {
			eval("window." + field + "_select = odin.cueSelectArrayData; ");
		}
		//alert(value+":value||field:"+field);
        if(eval("window."+field+"_select")){
            sel_data  = eval(field+"_select");
            for(i=0;i<sel_data.length;i++){
				//alert(sel_data[i][1]+"||valuee:"+value);
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(field,sel_data[i][0]);
					break;
                }
            }
        }
        //alert(field);
        //alert(row+"|"+column);
        //var editor = grid.getColumnModel().getCellEditor(column,row);
        //alert(grid.store.getAt(row).get(field));
        //alert(typeof(editor));
        //if(editor instanceof Ext.grid.GridEditor){
             //alert(1);
        //}
        //alert(editor.getValue());
    },
    doGridSelectAcc:function(value, params, record,rowIndex,colIndex,ds){
	    var selectColumnName = "pctChange";
	    var sel_data = eval(selectColumnName+"_select");
	    for(i=0;i<sel_data.length;i++){
	        if(sel_data[i][0] == value){
	              value = sel_data[i][1];
	              break;
	        }
	    }
	    return value;
	},
	renderDate:function(dateVal){
	   if(!dateVal||dateVal==""){
        	dateVal = new Date();
	    }else{
	     	if(typeof dateVal == 'string'){
	    		dateVal = Date.parseDate(dateVal,'Y-m-d');
	    	}
	    }
    	return Ext.util.Format.date(dateVal,'Y-m-d');
    },
//    billPrint:function(repid,queryName,param,preview){
//    	var strpreview="true";
//    	if(!preview){
//    		strpreview="false";
//    	}
//    	var url=contextPath+"/common/billPrintAction.do?repid="+repid+"&queryname="+queryName+"&param="+encodeURIComponent(encodeURIComponent(param))+"&preview="+strpreview;
//    	window.showModalDialog(url,null,"dialogWidth=0px;dialogHeight=0px");
//    },
    billPrint:function(repid,queryName,param,preview){
    	//var strpreview="true";
    	//if(!preview){
    	//	strpreview="false";
    	//}
    	var repmode="3";
    	if(!preview){
    		repmode="2";
    	}
    	var url=contextPath+"/common/billPrintAction.do?repid="+repid+"&queryname="+queryName+"&param="+encodeURIComponent(encodeURIComponent(param))+"&repmode="+repmode;
    	window.showModalDialog(url,null,"dialogWidth=0px;dialogHeight=0px");
    },
    reportPrint:function(repid,queryName,param,repmode){
    	if(!repmode){
    		repmode="5";
    	}
    	var url=contextPath+"/common/billPrintAction.do?repid="+repid+"&queryname="+queryName+"&param="+encodeURIComponent(encodeURIComponent(param))+"&repmode="+repmode;
    	window.showModalDialog(url,null,"dialogWidth=800px;dialogHeight=600px");
    },
    getGridJsonData:function(gridId,inputName){
        if(!inputName){
            inputName = gridId+"Data";
        }
        var grid = Ext.getCmp(gridId);
        var store = grid.store;
        var dataArray = new Array(store.data.length);
 		var gridLength = store.data.length;
        for(i=0;i<gridLength;i++){
            dataArray[i] = store.getAt(i).data; //store.data.length-(i+1)
        }
        var gridJsonStr = Ext.util.JSON.encode(dataArray);
        document.all(inputName).value = gridJsonStr;
        //alert(document.all(inputName).value);
        return gridJsonStr;
    },
    setGridJsonData:function(gridId,inputName){
        if(!inputName){
            inputName = gridId+"Data";
        }
        if(document.all(inputName).value!=null&&document.all(inputName).value!=""){
	        var jsonStr = Ext.util.JSON.decode(document.all(inputName).value);
	        Ext.getCmp(gridId).store.removeAll();
	        if(jsonStr!=null&&jsonStr!=""){
		        var grid = Ext.getCmp(gridId);
		        var store = grid.store;
		        var rsData = new Array(jsonStr.length);
		        for(i=0;i<jsonStr.length;i++){
		            //alert(Ext.util.JSON.encode(jsonStr[i]));
		            rsData[i] = new Ext.data.Record(jsonStr[i]);
		        }
		        store.add(rsData);
	        }
        }
    },
    //只取表格选中项到JsonData
    getCheckGridToJsonData:function(gridId,inputName){
        if(!inputName){
            inputName = gridId+"Data";
        }
        var grid = Ext.getCmp(gridId);
        var store = grid.store;
        var dataArray = new Array(store.data.length);
        var gridLength = store.data.length;
        for(i=0;i<gridLength;i++){
        	var rs = store.getAt(i);
        	if(rs.get('check')==true){
        		dataArray[i] = store.getAt(i).data; 
        	}
        }
        var gridJsonStr = Ext.util.JSON.encode(dataArray);
        document.all(inputName).value = gridJsonStr;
        return gridJsonStr;
    },
    //只取表格选中项的关键字到JsonData
    getCheckGridKeyToJsonData:function(gridId,inputName,keyName){
        if(!inputName){
            inputName = gridId+"Data";
        }
        var grid = Ext.getCmp(gridId);
        var store = grid.store;
        var dataArray = new Array(store.data.length);
        var gridLength = store.data.length;
        for(i=0;i<gridLength;i++){
        	var rs = store.getAt(i);
        	if(rs.get('check')==true){
        		dataArray[i] = store.getAt(i).get(keyName); 
        	}
        }
        var gridJsonStr = Ext.util.JSON.encode(dataArray);
        document.all(inputName).value = gridJsonStr;
        return gridJsonStr;
    },
    addGridRowData:function(gridId,dataObj,rowCount){
        var grid = Ext.getCmp(gridId);
        var store = grid.store;
        if(!rowCount){
           rowCount = 1;
        }
        var rsData = new Array(rowCount);
        for(i=0;i<rsData.length;i++){
			if (!dataObj) {
				rsData[i] = store.getAt(store.data.length - 1).copy(store.data.length);
			}else{
				rsData[i] = new store.reader.recordType(dataObj);
			}
        }
        store.insert(store.getCount(),rsData);
    },
    openOpLogList:function(){
    	var tabs=top.main.tabs;
    	var aid="oplog";
    	var atitle="操作日志中心";
    	
    	var str1 = document.location.href;
    	var s = str1.indexOf("122.225.26.90:8080");
    	
    	var src=contextPath+"/sys/MDOpLogListAction.do?functionid="+MDParam.functionid+"&location="+MDParam.location;
        if(s!=-1){
        	src="http://122.225.26.90:8080/insiis/sys/MDOpLogListAction.do?functionid="+MDParam.functionid+"&location="+MDParam.location;
        }
    	var tab=tabs.getItem(aid);
    	if (tab){tabs.remove(tab);}
    	top.main.addTab(atitle,aid,src);
    	
    },
    accCheckboxCol:function(value, params, record,rowIndex,colIndex,ds){
        var rtn = "";
        rtn += '<div class=\"x-grid-editor\">';
		rtn += '<div class=\"x-form-check-wrap\">';
        if(value==true){
            rtn += "<div ><input type='checkbox' alowCheck='true' name='col"+rowIndex+colIndex+"' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"change\")' checked />";
        }else{
            rtn += "<input type='checkbox' alowCheck='true' name='col"+rowIndex+colIndex+"' onclick='odin.accChecked(this,"+rowIndex+","+colIndex+",\"change\")' />";
        }
        rtn += '</div></div>';
		//for(obj in record){
		//	alert(obj);
		//}
        odin.checkboxds = ds;
        return rtn;
    },
    accChecked:function(obj,rowIndex,colIndex,colName,gridId){
		odin.cueCheckBoxChecked = obj.checked;
        if(obj.alowCheck=="false"){
            obj.checked=!obj.checked;
            return;
        }

        if(obj.checked){
			if (typeof(gridId)=='undefined'||(typeof(gridId)=='string'&&gridId == '')) {
				odin.checkboxds.getAt(rowIndex).set(colName, true);
			}else{
				odin.ext.getCmp(gridId).store.getAt(rowIndex).set(colName, true);
			}
        }else{
			if (typeof(gridId)=='undefined'||(typeof(gridId)=='string'&&gridId == '')) {
				odin.checkboxds.getAt(rowIndex).set(colName, false);
			}else{
				odin.ext.getCmp(gridId).store.getAt(rowIndex).set(colName, false);
			}
        }
		odin.checked = obj.cueCheckBoxChecked;
    },
    doFilterGridCueData:function(grid,filterFunc){
    	grid.store.filterBy(filterFunc);
    },
    doClearFilter:function(grid){
    	grid.store.clearFilter(false);
    },
    showErrorMessage:function(response){
    	var errmsg=response.mainMessage;
		if(response.detailMessage!=""){
			errmsg=errmsg+"\n详细信息:"+response.detailMessage;
		}
		alert(errmsg);
    },
   
	encode:Ext.encode,
	beforeedit:function(e){
		var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
		var cancel = e.cancel;
		//通过下面这句可以禁止当前单元格的编辑
		//e.cancel = true; 
	},
	/***************给select重新设置数据**************************/
	reSetSelectData:function(selectId,jsonData){
		var store = null;
		try{
			store = odin.ext.getCmp(selectId+"_combo").store;
			document.all(selectId).value = "";
		}catch(e){
			store = odin.ext.getCmp(selectId).store;
		}
		var count = store.getCount();
		//store.removeAll(); 使用它会有问题，当第一次对同一个对象使用此方法没问题，但以后就会报js出错
		//所以这里通过一条一条来remove数据
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
		var data = new Array(jsonData.length);
		for(i=0;i<jsonData.length;i++){
			data[i] = new odin.ext.data.Record(jsonData[i]);
		}
		store.add(data);
	},
	/***********统一的提交之前的全局校验函数，用来判断非空的是否有空的存在，不空的是否符合业务校验规则*******************/
	checkValue:function(userTestForm){
		var eles = userTestForm.elements;
		for(i=0;i<eles.length;i++){
			var obj = eles[i];
			odin.cueCheckObj = obj;	
			if(obj.required && obj.required == "true"){	
				if(obj.value==""){ //非空判断
					odin.alert(obj.label+"不能为空！",odin.doFocus);
					return false;
				}
			}
			if(obj.value!=null&&obj.value!=""){
				var eObj = odin.ext.getCmp(obj.name);
				if(eObj){
					if (!eObj.isValid(false)) {
						odin.alert(eObj.invalidText,odin.doFocus);
						return false;
					}
				}
				var eCObj = odin.ext.getCmp(obj.name+"_combo");
				if(eCObj){
					if (!eCObj.isValid(false)) {
						odin.alert(eObj.invalidText,odin.doFocus);
						return false;
					}
				}
			}
		}
		return true;
	},
	cueCheckObj:null,
	isSelectText:true,
	setInvalidMsg:function(id , nowMsg){
		var obj = odin.ext.getCmp(id);
		if(obj){
			obj.invalidText = nowMsg;
		}else{
			obj = odin.ext.getCmp(id+"_combo");
			obj.invalidText = nowMsg;
		}
	},
	doFocus:function (){
		if(odin.cueCheckObj!=null&&odin.cueCheckObj){
			try{
				if (odin.isSelectText==true) {
					odin.ext.getCmp(odin.cueCheckObj.name).focus(true);
				}
				else {
					odin.cueCheckObj.focus();
				}
				odin.cueCheckObj = null;
			}catch(e){
				var comboName = odin.cueCheckObj.name+"_combo";
				if(odin.ext.getCmp(comboName)){
					if(odin.isSelectText==true){
						odin.ext.getCmp(comboName).focus(true);
					}else{
						document.all(comboName).focus();
					}
				}
			}
		}
	}
	/******************************统一校验结束****************************************/
	,
	/*********select标签的两个ftl模版*************/
	showSelectCodeFtl:new Ext.XTemplate( /**显示代码的同时显示值的ftl文件，主要给下拉框用**/
		'<tpl for="."><div class="x-combo-list-item">',
		'{key}&nbsp;&nbsp;{value}',
		'</div>',
		'</tpl>'
	),
	showValueAndFilterCodeFtl:new Ext.XTemplate( /**只显示值的同时要根据输入的代码来智能选择值的ftl文件，主要给下拉框用**/
		'<tpl for="."><div class="x-combo-list-item">',
		'{value}',
		'</div>',
		'</tpl>'
	)
	/***********end  ftl****************/
	,
	getSelectDataToArray:function(selectId){ /***提取select组件的数据，将其转化成需要的数组型数据******/
		var store = odin.ext.getCmp(selectId).store;
		var length = store.getCount();
		var arrayData = new Array(length);
		for(i=0;i<length;i++){
			var temp = new Array(2);
			temp[0] = store.getAt(i).get('key');
			temp[1] = store.getAt(i).get('value');
			arrayData[i] = temp;
		}
		odin.cueSelectArrayData = arrayData;
	},
	cueSelectArrayData:new Array(0),
	accEditGridSelectColSelEve: function(record,index){ /***对编辑表格的下拉编辑时选择事件的默认处理***/
		if(this.fireEvent('beforeselect', this, record, index) !== false){
            this.setValue(record.data[this.valueField || this.displayField]);
            this.collapse();
            this.fireEvent('select', this, record, index);
        }
		odin.getSelectDataToArray(this.getId());
	},
	/**
	 * 普通通用查询
	 * @param {Object} params(为json对象，有两项，分别为querySQL即查询的sql或hql，还有就是sqlType，其表示查询的方式，可以为"SQL"或"HQL")
	 * @param {Object} succFunc 查询成功后要执行的函数
	 * @param {Object} failFunc 查询失败后要执行的函数
	 * @param {Object} sync 布尔类型，true则为同步，默认为false，即异步操作
	 * @param {Object} isMask 是否遮罩
	 */
	commonQuery:function(params,succFunc,failFunc,sync,isMask){ 
		var url = contextPath+"/common/commQueryAction.do?method=query";
		var req = odin.Ajax.request(url,params,succFunc,failFunc,sync,isMask);
		return req;
	},
	/**
	 * 为select store对象根据一定的查询条件和过滤条件重新加载数据
	 * @param {Object} objId 要加载数据的组件id
	 * @param {Object} aaa100 代码类别
	 * @param {Object} aaa105 参数分类
	 * @param {Object} filter 过滤条件
	 * @param {Object} isRemoveAllBeforeAdd 加载之前是否要清除以前的数据，默认清除（暂时没用，即都清除以前数据）
	 */
	loadDataForSelectStore:function(objId,aaa100,aaa105,filter,isRemoveAllBeforeAdd){
		var params = {};
		params.querySQL = " select distinct * from v_aa10 where aaa100='"+aaa100+"' ";
		if(aaa105!=null&&aaa105!=""){
			params.querySQL += " and aaa105='"+aaa105+"' ";
		}
		if(filter!=null&&filter!=""){
			params.querySQL += " and ("+filter+") ";
		}
		params.querySQL=params.querySQL+"  order by aaa102";
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.data;
		var selectData = null;
		if(data!=null&&data.length>0){
			selectData = new Array(data.length);
			for(i=0;i<data.length;i++){
				selectData[i] = {};
				selectData[i].key = data[i].aaa102;
				selectData[i].value = data[i].aaa103;
			}
		}
		if (selectData != null) {
			if (isRemoveAllBeforeAdd == false) {
			//
			}
			else {
				odin.reSetSelectData(objId, selectData);
			}
		}
	},
	ajaxSuccessFunc:function(responseTxt){ //空的ajax调用成功的处理函数
		//
	},/****对时间控件的一个readonly处理*****/
	setDateReadOnly:function(id,isReadOnly){
		if(isReadOnly==false){
			odin.ext.getCmp(id).menuListeners.select = odin.dateCanSetValue;
		}else{
			odin.ext.getCmp(id).menuListeners.select = odin.dateCanNotSetValue;
		}
	},
	dateCanSetValue:function(m,d){
		this.setValue(d);
		if(document.all(this.getId()).onchange){
			document.all(this.getId()).onchange();
		}
	},
	dateCanNotSetValue:function(m,d){
		//
	},
	/*********end 对时间控件的一个readonly处理********/
	/****对下拉控件的一个readonly处理*****/
	setComboReadOnly:function(id,isReadOnly){
		if(isReadOnly==false){
			odin.ext.getCmp(id+'_combo').onSelect = odin.comboCanSetValue;
		}else{
			odin.ext.getCmp(id+'_combo').onSelect = odin.comboCanNotSetValue;
		}
	},
	comboCanSetValue: function(record, index){
		if (this.fireEvent('beforeselect', this, record, index) !== false) {
			this.setValue(record.data[this.valueField || this.displayField]);
			this.collapse();
			this.fireEvent('select', this, record, index);
		}
	},
	comboCanNotSetValue:function(record, index){
		if(this.fireEvent('beforeselect', this, record, index) !== false){ }
	},
	/*****end 对下拉控件的一个readonly处理*****/
	
	/**
	  loadPageInTab 在Tabl中显示指定url的页面
	  参数: 
	     aid: 模块编码或者自定义字符串，如果需要保证只打开一个模块，请传入模块编码
	     url: 页面地址，不包含context， 例如 /page/.....
	     forced: 是否强制打开一个新tab
	     text: 标题，如果为空则取对应模块的名称
	  注意，请在业务页面中的JS调用此喊出 
	*/
	loadPageInTab:function(aid,url,forced,text){
	  var treenode = parent.tree.getNodeById(aid);
	  var title;
	  if (treenode){
	    if (text)
	      parent.addTab(text,treenode.id,parent.g_contextpath+url,forced);
	    else
	      parent.addTab(treenode.text,treenode.id,parent.g_contextpath+url,forced);
	  }
	  else{
	    if (text)
	      parent.addTab(text,aid,parent.g_contextpath+url,forced);
	    else
	      parent.addTab("",aid.id,parent.g_contextpath+url,forced);
	  }
	},
	doChangeDate: function(obj){ //对时间的一个处理，即当输入“Ymd”这种格式的时间时自动将其转化成“Y-m-d”这种日期格式的数据
		var date;
		if(obj.value.indexOf("-")==-1){
			date = Date.parseDate(obj.value,'Ymd');
		}else{
			date = Date.parseDate(obj.value,'Y-m-d');
		}
		obj.value = date.format('Y-m-d');
	},
	renderDate: function(dateVal){ //这个方法主要是为了解决编辑表格里的时间编辑列无法赋初值的问题，可根据需要修改下“Y-m”字符
		if (!dateVal || dateVal == "") {
			dateVal = new Date();
		}
		else {
			if (typeof dateVal == 'string') {
				dateVal = Date.parseDate(dateVal, 'Y-m-d');
			}
		}
		return Ext.util.Format.date(dateVal, 'Y-m-d');
	},
	/***********浮动div所使用的js**********/
	ClientWidth: function(){
		var theWidth = 0;
		if (window.innerWidth) {
			theWidth = window.innerWidth
		}else if (document.documentElement && document.documentElement.clientWidth) {
				theWidth = document.documentElement.clientWidth
		}else if (document.body) {
			theWidth = document.body.clientWidth
		}
		return theWidth;
	},
	ClientHeight: function(){
		var theHeight = 0;
		if (window.innerHeight) {
			theHeight = window.innerHeight
		}
		else 
			if (document.documentElement && document.documentElement.clientHeight) {
				theHeight = document.documentElement.clientHeight
			}
			else 
				if (document.body) {
					theHeight = document.body.clientHeight
				}
		return theHeight;
	},
	ScrollTop: function(){
		var theSTop = 0;
		if (document.body && odin.ext.isIE) {
			theSTop = document.body.scrollTop
		}
		else 
			if (document.documentElement) {
				theSTop = document.documentElement.scrollTop;
			}
		return theSTop;
	},
	close_event: function(){
		control = true;
		document.getElementById('floatZc').style.display = "none";
	},
	/***********end 浮动div所使用的js**********/	
	onKeyDown: function(){ //禁止回退即backspace
		if ((event.keyCode == 8) && (event.srcElement.type != "text" && event.srcElement.type != "textarea" && event.srcElement.type != "password")) {
			event.keyCode = 0;
			event.returnValue = false;
		}
		//将回车转换成tab键
		if( event.srcElement.type!='button'&& event.srcElement.type!='textarea'&&event.keyCode==13){
    		event.keyCode=9;
    	}
	},
	/*  
	*    round(Dight,How):数值格式化函数，Dight要  
	*    格式化的  数字，How要保留的小数位数。  
	*/  
	round: function(Dight, How){
		Dight = Math.round(Dight * Math.pow(10, How)) / Math.pow(10, How);
		return Dight;
	},
	/**
	 * 处理全选的问题
	 * @param {Object} gridId
	 * @param {Object} obj
	 * @param {Object} fieldName
	 */
	selectAllFunc:function(gridId,obj,fieldName){
		var store = odin.ext.getCmp(gridId).store;
		var value = false;
		if(obj.checked){
			value = true;
		}
		var length = store.getCount();
		for(index=0;index<length;index++){
			store.getAt(index).set(fieldName,value);
			//alert(index+":"+store.getCount());
		}
	},
    doAccSpecialkey:function(e){
		//alert('特殊按键');
		if(e.getKey()==e.ENTER){
				e.keyCode = 9;
		}
		if(e.isSpecialKey()){
            this.fireEvent("specialkey", this, e);
        }
	},
	/**
	 * 对于统计时的默认render函数，其所做的就是将统计结果保留小数点后两位
	 * @param {Object} v
	 * @param {Object} params
	 * @param {Object} data
	 */
	defaultSumRender:function(v, params, data){
		return odin.round(v,2);
	}
};     
Ext.namespace('odin.ext');          
odin.ext = Ext;

//将日期向后推n个月
Date.addMonth=function(d,n){
	var year=d.getYear();
	var month=d.getMonth()+n;
	var date=d.getDate();
	return new Date(year,month,date);
}	
//将日期转换成整型的年月
Date.getYM=function(d){
	var year=d.getYear();
	var month=d.getMonth()+1;
	return year*100+month;
}	
//将整型的年月向后推n个月
Date.addMonthYM=function(ym,n){
	var year=Math.floor(ym/100);
	var month=ym%100-1;
	var d=new Date(year,month,1);
	d=this.addMonth(d,n);
	return this.getYM(d);
}
document.onkeydown = odin.onKeyDown;  
//////////////对时间格式的控制///////////////////
function controlDate(obj,objLength){
	var date;
	if(obj.value.indexOf("-")==-1){
	    if(objLength<8){
	          alert("时间格式不对,少于8位,手动输时正确的格式为『19841028』！");
	          return false;
	    }
	    if(objLength>8){
	          alert("时间格式不对,大于8位,手动输时正确的格式为『19841028』！");
	          return false;
	    }			
		date = Date.parseDate(obj.value,'Ymd');
	}else{
		date = Date.parseDate(obj.value,'Y-m-d');
	}
	obj.value = date.format('Y-m-d');
}                                      

